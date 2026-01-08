package io.github.maxine.rental.web.app.service;

import io.github.maxine.rental.web.app.vo.user.LoginVo;
import io.github.maxine.rental.web.app.vo.user.UserInfoVo;

public interface LoginService {
    void sendCode(String phone);

    String login(LoginVo loginVo);

    UserInfoVo getLoginUserInfoById(Long userId);
}
