package hu.takeout.mapper;

import hu.takeout.pojo.User;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;


@Mapper
public interface UserMapper {


    //添加用户
    void insertUser(User user);

    //通过邮箱和密码查找用户
    User queryByEmail(String email);

    //存验证码
    @Insert("insert into verify_code(email,code,time,state) values(#{email},#{verifyCode},#{time},#{state})")
    void saveVerifyCode(String email,LocalDateTime time,Integer verifyCode,String state);

    //用邮件找验证码来注册或登录
    @Select("select code from verify_code where email = #{email} and state = #{state}")
    String getCodeByEmail(String email,String state);

    //根据邮箱和登录注册状态自动删除验证码
    @Delete("delete from verify_code where email = #{email} and state = #{state}")
    void deleteCodeByEmail(String email, String state);

    //添加地址
    @Insert("insert into address set email = #{email},address = #{address}")
    void addAddress(String email, String address);

    //删除地址
    @Delete("delete from address where address = #{address}")
    void deleteAddress(String address);
}
