package hu.takeout.service;

import hu.takeout.pojo.UserParam;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    boolean register(UserParam userParam);

    //邮箱密码登录
    boolean login(String email, String password);

    boolean sendRegisterEmail(String email);

    //邮箱验证码登录
    boolean loginEmail(String email,String verifyCode);

    //发送登录验证码
    void sendLoginEmail(String email);

    //新增地址
    void addAddress(String email, String address);

    //删除地址
    void deleteAddress(String address);
}
