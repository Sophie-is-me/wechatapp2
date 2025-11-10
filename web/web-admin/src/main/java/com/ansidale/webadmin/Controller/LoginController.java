package com.ansidale.webadmin.Controller;


import com.ansidale.utils.allresult.Result;
import com.ansidale.webadmin.service.UserProfileService;
import com.ansidale.webadmin.vo.CapchaVo;
import com.ansidale.webadmin.service.LoginService;
import com.ansidale.webadmin.vo.LoginResponseVo;
import com.ansidale.webadmin.vo.RegisterVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(name = "登录接口")
@RestController
@RequestMapping("/login")
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping("/loginUser")
    @Operation(summary = "管理员登录")
    public Result<LoginResponseVo> login(@RequestBody @Validated RegisterVo registerVo) {
        return Result.success(loginService.login(registerVo));
    }
}
