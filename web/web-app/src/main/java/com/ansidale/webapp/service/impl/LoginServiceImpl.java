package com.ansidale.webapp.service.impl;

import com.ansidale.entity.UserProfile;
import com.ansidale.utils.SmsUtil.CodeGenerator;
import com.ansidale.utils.allresult.BizException;
import com.ansidale.utils.util.AssertUtil;
import com.ansidale.utils.loginconfig.JwtUtils;
import com.ansidale.utils.util.PasswordUtil;
import com.ansidale.webapp.mapper.UserProfileMapper;
import com.ansidale.webapp.service.LoginService;
import com.ansidale.webapp.service.SmsService;
import com.ansidale.webapp.vo.CapchaVo;
import com.ansidale.webapp.vo.LoginResponseVo;
import com.ansidale.webapp.vo.LoginVo;
import com.ansidale.webapp.vo.SmsUpdatePasswordVo;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.wf.captcha.SpecCaptcha;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class LoginServiceImpl implements LoginService {
    @Autowired
    private StringRedisTemplate stringRedisTemplate;
    @Autowired
    private UserProfileMapper userProfileMapper;
    @Autowired
    private SmsService smsService;
    @Autowired
    private StringRedisTemplate redisTemplate;

    @Override
    public CapchaVo getCaptcha() {
        SpecCaptcha specCaptcha = new SpecCaptcha(130, 48, 4);//验证码的长宽，验证码长度
        String key = "app:login:" + UUID.randomUUID();  //生成一个唯一标识
        String code = specCaptcha.text().toLowerCase();//验证码文本内容，不区分大小写
        stringRedisTemplate.opsForValue().set(key, code, 60, TimeUnit.SECONDS);//将验证码文本内容存入redis，有效期60秒
        return new CapchaVo(key, specCaptcha.toBase64());//返回验证码图片的base64编码和唯一标识，前端用这个唯一标识去获取验证码文本内容
    }

    @Override
    public Object login(LoginVo loginVo) {
        AssertUtil.notNull(loginVo.getCaptchaCode(), 400, "验证码不能为空");
        String code = stringRedisTemplate.opsForValue().get(loginVo.getCaptchaKey());//根据唯一标识获取验证码文本内容

        AssertUtil.notNull(code, 400, "验证码已过期");
        AssertUtil.equals(code, loginVo.getCaptchaCode().toLowerCase(), 400, "验证码错误");
        UserProfile userProfile = userProfileMapper.selectOneByPhone(loginVo.getPhone());//根据手机号查询用户信息

        AssertUtil.equals(userProfile.getRole(), "user", 400, "非法权限");
        AssertUtil.notNull(userProfile, 400, "用户不存在");
        AssertUtil.checkPassword(loginVo.getPassword(), userProfile.getPassword(), 400, "密码错误");
        String token = JwtUtils.createToken(userProfile.getId(), userProfile.getPhone());//生成token
        return new LoginResponseVo(token, userProfile);
    }

    @Override
    public Boolean getSms(String phone) {
        // 限流：1分钟内只能发一次
        String limitKey = "sms:time" + phone;
        AssertUtil.isTrue(redisTemplate.hasKey(limitKey), 400, "请勿频繁发送验证码");// 判断是否已经发送了验证码
        String code = CodeGenerator.generateCode();
        // 先调用短信服务
        boolean sent = smsService.send(phone, code);
        AssertUtil.isTrue(!sent, 400, "发送验证码失败");
        // 存验证码（2分钟有效）
        String key = "sms:" + phone;
        redisTemplate.opsForValue().set(key, code, 2, TimeUnit.MINUTES);
        // 记录发送频率（1分钟限流）
        redisTemplate.opsForValue().set(limitKey, "1", 1, TimeUnit.MINUTES);
        return sent;
    }


    @Override
    public Integer smsupdatepassword(SmsUpdatePasswordVo smsUpdatePasswordVo) {
        AssertUtil.notNull(smsUpdatePasswordVo.getSmsCode(), 400, "验证码不能为空");
        String key = "sms:" + smsUpdatePasswordVo.getPhone();
        String code = redisTemplate.opsForValue().get(key);
        AssertUtil.notNull(code, 400, "验证码不存在");
        AssertUtil.equals(code, smsUpdatePasswordVo.getSmsCode(), 400, "验证码错误");
        redisTemplate.delete(key);
        return userProfileMapper.update(null, new LambdaUpdateWrapper<UserProfile>()
                .eq(UserProfile::getPhone, smsUpdatePasswordVo.getPhone())
                .set(UserProfile::getPassword, PasswordUtil.encryptPassword(smsUpdatePasswordVo.getNewPassword())));
    }
}
