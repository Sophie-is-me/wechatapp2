package com.ansidale.webadmin.service;

import com.ansidale.webadmin.vo.CapchaVo;
import com.ansidale.webadmin.vo.LoginResponseVo;
import com.ansidale.webadmin.vo.RegisterVo;

public interface LoginService {
    LoginResponseVo login(RegisterVo registerVo);
}
