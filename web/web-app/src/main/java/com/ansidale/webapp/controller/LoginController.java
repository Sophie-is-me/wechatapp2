package com.ansidale.webapp.controller;

import com.ansidale.utils.allresult.Result;
import com.ansidale.webapp.Dto.WxLoginDto;
import com.ansidale.webapp.service.LoginService;
import com.ansidale.webapp.service.UserProfileService;
import com.ansidale.webapp.service.impl.WxLoginService;
import com.ansidale.webapp.vo.CapchaVo;
import com.ansidale.webapp.vo.LoginVo;
import com.ansidale.webapp.vo.RegisterVo;
import com.ansidale.webapp.vo.SmsUpdatePasswordVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Tag(name = "登录接口")
@RestController
@RequestMapping("/login")
public class LoginController {
    @Autowired
    private LoginService loginService;
    @Autowired
    private WxLoginService wxLoginService;
    @Autowired
    private UserProfileService userProfileService;

    @GetMapping("/getCaptcha")
    @Operation(summary = "获取图形验证码")
    public Result<CapchaVo> getCaptcha() {
        return Result.success(loginService.getCaptcha());
    }

    @PostMapping("/loginUser")
    @Operation(summary = "用户登录")
    public Result<Object> login(@RequestBody LoginVo loginVo) {
        return Result.success(loginService.login(loginVo));
    }

    @PostMapping("/WxLogin")
    @Operation(summary = "微信登录")
    public Result<Map<String,Object>> WxLogin(@RequestBody WxLoginDto wxLoginDto)  {
        return Result.success(wxLoginService.loginAndSaveUser(wxLoginDto));
    }

    @PostMapping("/enroll")
    @Operation(summary = "用户注册")
    public Result<Integer> enroll(@Validated @RequestBody RegisterVo registerVo) {
        return Result.success(userProfileService.enroll(registerVo));
    }
    @PostMapping("/getSms")
    @Operation(summary = "获取短信验证码")
    public Result<Boolean> getSms(@RequestParam("phone") String phone) {
        return Result.success(loginService.getSms(phone));
    }

    @PostMapping("/updatePassword")
    @Operation(summary = "通过短信验证码修改密码")
    public Result<Integer> updatePassword(@RequestBody SmsUpdatePasswordVo smsUpdatePasswordVo) {
        return Result.success(loginService.smsupdatepassword(smsUpdatePasswordVo));
    }

}
