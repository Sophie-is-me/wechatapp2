package com.ansidale.webapp.controller;

import com.ansidale.entity.*;
import com.ansidale.utils.util.AssertUtil;
import com.ansidale.utils.util.BeanCopyUtils;
import com.ansidale.utils.loginconfig.LoginUserHolder;
import com.ansidale.utils.allresult.Result;
import com.ansidale.webapp.Dto.UserAddressDto;
import com.ansidale.webapp.Dto.UserProfileDTO;
import com.ansidale.webapp.service.*;
import com.ansidale.webapp.vo.UserAddressVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Tag(name = "个人用户接口")
//个人用户接口
@RestController
@RequestMapping("/app/user")
public class UserController {

    @Autowired
    private UserAddressService userAddressService;
    @Autowired
    private ProvinceInfoService provinceInfoService;
    @Autowired
    private CityInfoService cityInfoService;
    @Autowired
    private DistrictInfoService districtInfoService;
    @Autowired
    private UserProfileService userProfileService;
    @Autowired
    private UserPointsService userPointsService;


    @PostMapping("/address")
    @Operation(summary = "添加收货地址")
    public Result<Boolean> addAddress(@RequestBody UserAddressDto userAddressDto) {
        Long userId = LoginUserHolder.getLoginUser().getUserId();// 获取当前用户id
        UserAddress userAddress = new UserAddress();
        BeanUtils.copyProperties(userAddressDto, userAddress);
        userAddress.setUserId(userId);
        return userAddressService.save(userAddress) ? Result.success(true) : Result.error("添加失败");

    }

    @DeleteMapping("/address")
    @Operation(summary = "清空所有收货地址")
    public Result<Boolean> deleteAllAddress() {
        Long userId = LoginUserHolder.getLoginUser().getUserId();// 获取当前用户id
        LambdaQueryWrapper<UserAddress> userAddressLambdaQueryWrapper = new LambdaQueryWrapper<UserAddress>()
                .eq(UserAddress::getUserId, userId);
        return userAddressService.remove(userAddressLambdaQueryWrapper) ? Result.success(true) : Result.error("删除失败");
    }

    @GetMapping("/address")
    @Operation(summary = "查询所有收货地址")
    public Result<List<UserAddressVo>> getAddress() {
        Long userId = LoginUserHolder.getLoginUser().getUserId();// 获取当前用户id
        return Result.success(userAddressService.addresslist(userId));
    }
    @DeleteMapping("/allAddress")
    @Operation(summary = "根据地址id删除地址")
    public Result<Boolean> deleteAddress(@RequestParam("id") Long id) {
        return userAddressService.removeById(id) ? Result.success(true) : Result.error("删除失败");
    }

    @GetMapping("/provinces")
    @Operation(summary = "查询所有省份")
    public Result<List<ProvinceInfo>> getProvinces() {
        return Result.success(provinceInfoService.list());
    }

    @GetMapping("/cities")
    @Operation(summary = "根据省份ID查询城市")
    public Result<List<CityInfo>> getCities(@RequestParam("provinceId") Long provinceId) {
        AssertUtil.notNull(provinceId, 400, "省份ID不能为空");

        LambdaQueryWrapper<CityInfo> query = new LambdaQueryWrapper<CityInfo>()
                .eq(CityInfo::getProvinceId, provinceId);
        return Result.success(cityInfoService.list(query));
    }

    @GetMapping("/districts")
    @Operation(summary = "根据城市ID查询区县")
    public Result<List<DistrictInfo>> getDistricts(@RequestParam("cityId") Long cityId) {
        AssertUtil.notNull(cityId, 400, "城市ID不能为空");
        LambdaQueryWrapper<DistrictInfo> query = new LambdaQueryWrapper<DistrictInfo>()
                .eq(DistrictInfo::getCityId, cityId);
        return Result.success(districtInfoService.list(query));
    }

    @PostMapping("/updateUser")
    @Operation(summary = "修改个人用户信息")
    public Result<Boolean> Update(@RequestBody UserProfileDTO userProfileDTO) {
        Long userId = LoginUserHolder.getLoginUser().getUserId();// 获取当前用户id
        UserProfile userProfile = new UserProfile();//将userProfileDTO中的非空属性复制到userProfile中
        userProfile.setId(userId);//将userProfileDTO中的非空属性复制到userProfile中
        BeanUtils.copyProperties(userProfileDTO, userProfile, BeanCopyUtils.getNullPropertyNames(userProfileDTO));//将userProfileDTO中的非空属性复制到userProfile中
        return userProfileService.updateById(userProfile) ? Result.success(true) : Result.error("保存失败");//保存或更新用户信息
    }

    @PostMapping("/avatar")
    @Operation(summary = "修改头像")
    public ResponseEntity<String> updateAvatar(@RequestParam("avatar") MultipartFile avatar) {
        if (avatar.isEmpty()) {
            return ResponseEntity.badRequest().body("文件为空");
        }
        String contentType = avatar.getContentType();
        if (!contentType.startsWith("image/")) {
            return ResponseEntity.badRequest().body("文件类型不支持");
        }

        // 保存文件
        String filename = UUID.randomUUID() + "_" + avatar.getOriginalFilename();//文件名
        String uploadDir = "C:\\Users\\gzh\\Pictures\\uploads"; // 服务器上真实存在的目录
        Path path = Paths.get(uploadDir, filename);
        try {
            Files.copy(avatar.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("保存失败");
        }
        Long userId = LoginUserHolder.getLoginUser().getUserId();// 获取当前用户id
        // 更新用户信息
        userProfileService.updateAvatar(userId, "/uploads/" + filename);

        return ResponseEntity.ok("上传成功");
    }


    @PostMapping("/password")
    @Operation(summary = "修改密码")
    public Result<Boolean> updatePassword(@RequestParam("oldpassword") String oldPassword, @RequestParam("newPassword") String newPassword) {
        if (oldPassword.isEmpty() || newPassword.isEmpty()) {
            return Result.error("密码不能为空");
        }
        Long userId = LoginUserHolder.getLoginUser().getUserId();// 获取当前用户id
        AssertUtil.notNull(userId, 400, "无效的 token");
        return userProfileService.updatePassword(userId, oldPassword, newPassword) ? Result.success(true) : Result.error("旧密码错误或修改失败");
    }


    @GetMapping("/points")
    @Operation(summary = "查询用户积分")
    public Result<UserPoints> getPoints() {
        Long userId = LoginUserHolder.getLoginUser().getUserId();// 获取当前用户id
        return Result.success(userPointsService.getById(userId));
    }

}
