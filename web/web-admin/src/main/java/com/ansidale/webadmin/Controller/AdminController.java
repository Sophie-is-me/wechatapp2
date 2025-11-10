package com.ansidale.webadmin.Controller;

import com.ansidale.entity.UserProfile;
import com.ansidale.utils.allenum.RoleEnum;
import com.ansidale.utils.allresult.Result;
import com.ansidale.webadmin.service.UserProfileService;
import com.ansidale.webadmin.vo.LoginVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(name = "管理员接口")
@RestController
@RequestMapping("/admin/superadmin")
public class AdminController {

    @Autowired
    private UserProfileService userProfileService;


    @PostMapping("/enroll")
    @Operation(summary = "新增用户")
    public Result<Integer> enroll(@Validated @RequestBody LoginVo loginVo) {
        return Result.success(userProfileService.enroll(loginVo));
    }

    @DeleteMapping("/deleteByPhone")
    @Operation(summary = "禁用用户")
    public Result<Boolean> deleteById(@RequestParam("Phone") String Phone) {
        return Result.success(userProfileService.remove(
                new LambdaQueryWrapper<UserProfile>()
                        .eq(UserProfile::getPhone, Phone)
        ));
    }

    @PostMapping("/restore")
    @Operation(summary = "恢复用户")
    public Result<Boolean> restore(@RequestParam("phone") String phone) {
        return Result.success(userProfileService.restore(phone) > 0);
    }

    @PostMapping("/role")
    @Operation(summary = "修改用户角色")
    public Result<Boolean> restore(@RequestParam("phone") String phone, @RequestParam("roleEnum") RoleEnum roleEnum) {
        return Result.success(userProfileService.update(
                new LambdaUpdateWrapper<UserProfile>()
                        .eq(UserProfile::getPhone, phone)
                        .set(UserProfile::getRole, roleEnum.getCode())
        ));
    }


    @GetMapping("/list")
    @Operation(summary = "分页查询用户列表")
    public Result<IPage<UserProfile>> list(@RequestParam(name = "current", defaultValue = "1") Integer current,
                                           @RequestParam(name = "size", defaultValue = "10") Integer size,
                                           @RequestParam(name = "role", required = false) RoleEnum role) {
        return Result.success(userProfileService.getuserList(current, size, role));

    }

}
