package hu.takeout.controller;

import hu.takeout.pojo.Result;
import hu.takeout.pojo.UserParam;
import hu.takeout.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@Slf4j
@RestController
@CrossOrigin
public class UserController {

    @Autowired
    private UserService userService;

    //发送邮箱注册验证
    @CrossOrigin
    @GetMapping("email/register")
    public Result emailRegister(String email){
        userService.sendRegisterEmail(email);
        return Result.success();
    }

    //用户注册
    @CrossOrigin
    @PostMapping("/takeout/user/register")
    public Result register(@RequestBody UserParam userParam) {
        log.info("用户注册,用户名{},密码{},邮箱{},验证码{}", userParam.getUsername(), userParam.getPassword(), userParam.getEmail(),userParam.getCode());
        Boolean outcome = userService.register(userParam);
        if (outcome){
            return Result.success("注册成功");
        }
        return Result.error("验证码错误");
    }

    //用户登录(邮箱密码)

    @GetMapping("takeout/user/login")
    public Result login(String email,String password) {
        Boolean outcome = userService.login(email,password);
        if(outcome) {
            return Result.success("登录成功");
        }
        return Result.error("账号或密码错误");
        }

    //发送邮箱登录验证
    @CrossOrigin
    @GetMapping("email/login")
    public Result emailLogin(String email) {
        log.info("发送登录验证,邮箱{}",email);
        userService.sendLoginEmail(email);
        return Result.success();

    }
    //用户登录(邮箱验证码)
    @CrossOrigin
    @GetMapping("takeout/user/loginEmail")
    public Result loginEmail(String email,String code) {
        Boolean outcome = userService.loginEmail(email,code);
        if(outcome) {
            return Result.success("登录成功");
        }
        return Result.error("验证码错误");
    }

    //新增地址
    @GetMapping("takeout/user/addAddress")
    public Result addAddress(String email,String address){
        log.info("新增地址,邮箱:{},地址:{}",email,address);
        userService.addAddress(email,address);
        return Result.success("添加成功");
    }

    //删除地址
    @GetMapping("takeout/user/deleteAddress")
    public Result deleteAddress(String address){
        log.info("删除地址,地址:{}",address);
        userService.deleteAddress(address);
        return Result.success("删除成功");
    }

}
