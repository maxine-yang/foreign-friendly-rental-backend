package io.github.maxine.rental.web.app.controller.login;


import io.github.maxine.rental.common.login.LoginUserHolder;
import io.github.maxine.rental.common.result.Result;
import io.github.maxine.rental.web.app.service.LoginService;
import io.github.maxine.rental.web.app.vo.user.LoginVo;
import io.github.maxine.rental.web.app.vo.user.UserInfoVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "登录管理")
@RestController
@RequestMapping("/app/")
public class LoginController {

    @Autowired
    private LoginService service;

    @GetMapping("login/getCode")
    @Operation(summary = "获取短信验证码")
    public Result getCode(@RequestParam String phone) {
        service.sendCode(phone);
        return Result.ok();
    }

    @PostMapping("login")
    @Operation(summary = "登录")
    public Result<String> login(@RequestBody LoginVo loginVo) {
        String token = service.login(loginVo);
        return Result.ok(token);
    }

    @GetMapping("info")
    @Operation(summary = "获取登录用户信息")
    public Result<UserInfoVo> info() {
        UserInfoVo userInfoVo = service.getLoginUserInfoById(LoginUserHolder.getLoginUser().getUserId());
        return Result.ok(userInfoVo);
    }
}

