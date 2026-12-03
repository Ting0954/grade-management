package com.lab.score.service;

import com.lab.score.entity.User;

/**
 * 登录 Service（实验三会话场景）。
 * 实验三为聚焦 HttpSession 与过滤器，演示账号在本类中硬编码校验：admin / 123456。
 * 正式项目应建立 user 表并通过 UserDao 查询（实验四/五个人项目完善）。
 */
public class UserService {

    /** 演示账号（仅用于本地实验三会话演示） */
    private static final String DEMO_USERNAME = "admin";
    private static final String DEMO_PASSWORD = "123456";

    /**
     * 校验用户名密码。
     *
     * @return 校验通过返回 User 对象；失败返回 null
     */
    public User login(String username, String password) {
        if (DEMO_USERNAME.equals(username) && DEMO_PASSWORD.equals(password)) {
            return new User(DEMO_USERNAME, "系统管理员");
        }
        return null;
    }
}
