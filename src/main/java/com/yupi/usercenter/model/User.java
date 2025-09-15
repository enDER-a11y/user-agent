package com.yupi.usercenter.model;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("`user`")
//要与数据库表中的一致,赋值
public class User {
    private Long id;
    private String name;
    private Integer age;
    private String email;
}
