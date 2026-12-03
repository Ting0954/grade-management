package com.lab.score.entity;

/**
 * 登录用户实体（实验三会话场景）。
 * 实验三为聚焦 HttpSession 与过滤器，演示账号在 UserService 中校验；
 * 正式项目应建立 user 表并通过 UserDao 持久化（实验四/五个人项目完善）。
 */
public class User {

    private String username;
    private String realName;

    public User() {
    }

    public User(String username, String realName) {
        this.username = username;
        this.realName = realName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }
}
