package com.ansidale.webadmin.vo;

import com.ansidale.entity.UserProfile;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseVo {
    private String token;
    private UserProfile userProfile;

}