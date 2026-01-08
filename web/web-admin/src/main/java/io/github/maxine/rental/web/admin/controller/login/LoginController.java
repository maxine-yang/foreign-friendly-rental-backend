package io.github.maxine.rental.web.admin.controller.login;


import io.github.maxine.rental.common.login.LoginUserHolder;
import io.github.maxine.rental.common.result.Result;
import io.github.maxine.rental.common.utils.JwtUtil;
import io.github.maxine.rental.web.admin.service.LoginService;
import io.github.maxine.rental.web.admin.vo.login.CaptchaVo;
import io.github.maxine.rental.web.admin.vo.login.LoginVo;
import io.github.maxine.rental.web.admin.vo.system.user.SystemUserInfoVo;
import io.jsonwebtoken.Claims;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "后台管理系统登录管理")
@RestController
@RequestMapping("/admin")
public class LoginController {

    @Autowired
    private LoginService service;

    @Operation(summary = "获取图形验证码")
    @GetMapping("login/captcha")
    public Result<CaptchaVo> getCaptcha() {
        CaptchaVo captchaVo = service.getCaptcha();
        return Result.ok(captchaVo);
    }

    @Operation(summary = "登录")
    @PostMapping("login")
    public Result<String> login(@RequestBody LoginVo loginVo) {
        String jwt = service.login(loginVo);
        return Result.ok(jwt);
    }

    @Operation(summary = "获取登陆用户个人信息")
    @GetMapping("info")
    public Result<SystemUserInfoVo> info() {
        System.out.println(Thread.currentThread().getName());
        Long userId = LoginUserHolder.getLoginUser().getUserId();
        SystemUserInfoVo systemUserInfoVo = service.getUserInfoById(userId);
        return Result.ok(systemUserInfoVo);
    }
}