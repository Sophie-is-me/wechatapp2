package com.ansidale.webapp.vo;

import com.ansidale.entity.UserProfile;
import com.baomidou.mybatisplus.annotation.TableLogic;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseVo {
    @Schema(description = "token")
    private String token;
    @Schema(description = "用户信息")
    private UserProfile userProfile;

}
