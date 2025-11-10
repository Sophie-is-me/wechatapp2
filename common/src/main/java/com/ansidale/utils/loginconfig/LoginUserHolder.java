package com.ansidale.utils.loginconfig;

public class LoginUserHolder {

    private static final ThreadLocal<LoginUser> USER_THREAD_LOCAL = new ThreadLocal<>();

    public static void setLoginUser(LoginUser user) {
        USER_THREAD_LOCAL.set(user);
    }

    public static LoginUser getLoginUser() {
        return USER_THREAD_LOCAL.get();
    }

    public static void clear() {
        USER_THREAD_LOCAL.remove();
    }

}

