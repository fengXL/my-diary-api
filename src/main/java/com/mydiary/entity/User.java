package com.mydiary.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户实体，对应表 user
 *
 * @author my-diary
 */
@Data
public class User {

    /** 用户ID */
    private Long id;

    /** 用户名（登录账号） */
    private String username;

    /** 密码（BCrypt 密文） */
    private String password;

    /** 昵称（注册时默认同用户名） */
    private String nickname;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}
