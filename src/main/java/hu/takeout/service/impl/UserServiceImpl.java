package hu.takeout.service.impl;

import hu.takeout.mapper.UserMapper;
import hu.takeout.pojo.UserParam;
import hu.takeout.pojo.User;
import hu.takeout.service.UserService;
import hu.takeout.utils.MailUtil;

import hu.takeout.utils.TimeTask;
import hu.takeout.utils.TimeTask1;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.lang.module.Configuration;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    //用户注册
    @Override
    public boolean register(UserParam userParam) {
        //注册验证码状态是0
        String state = "0";
        //获取邮箱验证码
        String email = userParam.getEmail();
        String verifyCode = userMapper.getCodeByEmail(email,state);

        //获取表单中提交的验证信息
        String code = userParam.getCode();

        //验证
        if (email == null || email.isEmpty()) {
            return false;
        }else if(!Objects.equals(verifyCode, code)) {
            return false;
        }
        User user = new User(userParam.getUsername(),userParam.getPassword(),userParam.getEmail());

        userMapper.insertUser(user);

        return true;
    }

    @Override
    public boolean login(String email, String password) {
        User user = userMapper.queryByEmail(email);

        if(!user.getPassword().equals(password)) {
            return false;
        }
        return true;
    }

    //发送邮件并在一定时间删除验证码

    @Autowired
    private MailUtil mailUtil;
    @Autowired
    private TimeTask1 timeTask1;
    @Autowired
    private TimeTask timeTask;


    //存注册的验证码
    @Override

    public boolean sendRegisterEmail(String email) {
        //注册验证码状态为0
        String state = "0";
        LocalDateTime time = LocalDateTime.now();
        Integer verifyCode =  mailUtil.sendEmail(email,state);
        userMapper.saveVerifyCode(email,time,verifyCode,state);
        log.info("发送的邮箱:{},验证码:{}",email,verifyCode);
        //错误情况,new一个timeTask会中断注入,导致mapper为null

//        Timer timer = new Timer();
//        TimeTask timeTask = new TimeTask();
//        timeTask.setEmail(email);
//        timeTask.setState(state);
//        timer.schedule(timeTask,2000L);

//        //定时删除存入数据库的验证码
//        timeTask.setEmail(email);
//        timeTask.setState(state);
//
//        Timer timer = new Timer();
//        timer.schedule(timeTask,5 * 1000L);
        //调用工具类中的方法将验证码定时删除
        timeTask1.setState(state);
        timeTask1.setEmail(email);
        timeTask1.startTimer();

        return true;
    }

    //登录邮箱验证
    @Override
    public boolean loginEmail(String email,String verifyCode) {
        //登录验证码状态是1
        String state = "1";
        //获取数据库中存储的验证码
        String code = userMapper.getCodeByEmail(email,state);
        return Objects.equals(verifyCode, code);
    }

    //存登录的验证码
    @Override
    public void sendLoginEmail(String email) {
        //登录验证码状态为1
        String state = "1";
        LocalDateTime time = LocalDateTime.now();
        Integer verifyCode =  mailUtil.sendEmail(email,state);
        userMapper.saveVerifyCode(email,time,verifyCode,state);
        //定时删除存入数据库的验证码
        timeTask1.setState(state);
        timeTask1.setEmail(email);
        timeTask1.startTimer();
    }

    @Override
    public void addAddress(String email, String address) {
        userMapper.addAddress(email,address);
    }

    @Override
    public void deleteAddress(String address) {
        userMapper.deleteAddress(address);
    }
}
