package hu.takeout.mapper;

import hu.takeout.pojo.Employee;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface EmployeeMapper {

    //新增员工
    @Insert("insert into employee(name,username,password,email,sex) values (#{name},#{username},#{password},#{email},#{sex})")
    void insertEmployee(Employee employee);

    //根据id删除员工
    @Delete("delete from employee where id = #{id}")
    void deleteEmployeeById(Integer id);

    //修改员工信息
    void updateEmployee(Employee employee);

    //查询员工
    Employee selectEmployee(Employee employee);

    //老板登录
    @Select("select password from admin where account = #{account}")
    String adminLogin(String account);
}
