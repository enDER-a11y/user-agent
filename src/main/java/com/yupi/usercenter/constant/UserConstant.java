package com.yupi.usercenter.constant;

//因为接口里面的属性都是常量，所以这里定义成常量类
public interface UserConstant {
    /**
     * 登录态键
     */
    String USER_LOGIN_STATE = "userLoginState";

    /**
     * 默认权限
     */
    int DEFAULT_ROLE=0;
    int ADMIN_ROLE=1;
}
