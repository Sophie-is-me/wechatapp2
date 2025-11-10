package com.ansidale.utils.util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    // 对密码进行加密
    public static String encryptPassword(String password) {
        // 使用 BCrypt 提供的 hashpw 方法进行加密
        // gensalt 方法生成一个盐值，12 表示强度
        return BCrypt.hashpw(password, BCrypt.gensalt(12));
    }

    // 验证密码是否正确
    public static boolean checkPassword(String password, String hashedPassword) {
        // 使用 BCrypt 提供的 checkpw 方法来验证密码
        return BCrypt.checkpw(password, hashedPassword);
    }

    public static void main(String[] args) {
        String plainPassword = "mySecurePassword";

        // 加密密码
        String encryptedPassword = encryptPassword(plainPassword);
        System.out.println("Encrypted Password: " + encryptedPassword);

        // 验证密码
        boolean isPasswordValid = checkPassword(plainPassword, encryptedPassword);
        System.out.println("Password valid: " + isPasswordValid);  // 预计输出 true
    }
}
