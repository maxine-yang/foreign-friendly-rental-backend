package io.github.maxine.rental.web.admin.service;

import io.github.maxine.rental.web.admin.vo.login.CaptchaVo;
import io.github.maxine.rental.web.admin.vo.login.LoginVo;
import io.github.maxine.rental.web.admin.vo.system.user.SystemUserInfoVo;

public interface LoginService {

    CaptchaVo getCaptcha();


    String login(LoginVo loginVo);

    SystemUserInfoVo getUserInfoById(Long userId);
}
