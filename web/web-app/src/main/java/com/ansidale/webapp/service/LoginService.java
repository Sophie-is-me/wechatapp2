package com.ansidale.webapp.service;

import com.ansidale.webapp.vo.CapchaVo;
import com.ansidale.webapp.vo.LoginVo;
import com.ansidale.webapp.vo.SmsUpdatePasswordVo;

public interface LoginService {


    CapchaVo getCaptcha();

    Object login(LoginVo loginVo);

    Boolean getSms(String phone);

    Integer smsupdatepassword(SmsUpdatePasswordVo smsUpdatePasswordVo);

}
