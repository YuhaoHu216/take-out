package hu.takeout.controller;

import hu.takeout.pojo.Result;
import hu.takeout.pojo.UserParam;
import hu.takeout.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;



@Slf4j
@RestController
public class UserController {

    @Autowired
    private UserService userService;

    //发送邮箱注册验证
    @GetMapping("email/register")
    public Result emailRegister(String email){
        userService.sendRegisterEmail(email);
        return Result.success();
    }

    //用户注册
    @GetMapping("/takeout/user/register")
    public Result register(@RequestBody UserParam userParam) {
        log.info("用户注册,用户名{},密码{},邮箱{},验证码{}", userParam.getUsername(), userParam.getPassword(), userParam.getEmail(),userParam.getCode());
        userService.register(userParam);
        return Result.success();
    }

    //用户登录(邮箱密码)
    @GetMapping("takeout/user/login")
    public Result login(String email,String password) {
        userService.login(email,password);
        return Result.success();
    }

    //发送邮箱登录验证
    @GetMapping("email/login")
    public Result emailLogin(String email) {
        log.info("发送登录验证,邮箱{}",email);
        userService.sendLoginEmail(email);
        return Result.success();

    }
    //用户登录(邮箱验证码)
    @GetMapping("takeout/user/loginEmail")
    public Result loginEmail(String email,String verifyCode) {
        userService.loginEmail(email,verifyCode);
        return Result.success();
    }
}
