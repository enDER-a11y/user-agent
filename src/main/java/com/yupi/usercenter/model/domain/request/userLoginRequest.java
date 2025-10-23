package com.yupi.usercenter.model.domain.request;

import lombok.Data;

import java.io.Serializable;

@Data
public class userLoginRequest implements Serializable {
    private static final long serialVersionUID = 6337816002366252675L;
    private String userAccount;
    private String userPassword;
}
