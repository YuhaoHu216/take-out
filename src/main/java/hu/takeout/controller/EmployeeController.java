package hu.takeout.controller;

import hu.takeout.pojo.Employee;
import hu.takeout.pojo.Result;
import hu.takeout.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@CrossOrigin
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    //进行员工管理,增删改查
    @GetMapping("takeout/employee/add")
    public Result addEmployee( @RequestBody Employee employee ) {
        log.info("新增员工操作,员工{}",employee);
        employeeService.addEmployee(employee);
        return Result.success("添加成功");
    }

    //根据id删除员工
    @GetMapping("takeout/employee/delete")
    public Result deleteEmployee(Integer id) {
        log.info("删除员工,id={}",id);
        employeeService.deleteEmployee(id);
        return Result.success();
    }

    //修改员工信息
    @GetMapping("takeout/employee/update")
    public Result updateEmployee( @RequestBody Employee employee ) {
        log.info("修改员工信息,员工{}",employee);
        employeeService.updateEmployee(employee);
        return Result.success();
    }

    //查询员工
    @GetMapping("takeout/employee/select")
    public Result selectEmployee(@RequestBody Employee employee ) {
        log.info("查询员工:{}",employee);
        Employee e = employeeService.selectEmployee(employee);
        return Result.success(e);
    }

    @GetMapping("takeout/admin/login")
    public Result adminLogin(String email,String password){
        log.info("老板登录,邮箱:{},密码:{}",email,password);
        Boolean outcome = employeeService.adminLogin(email,password);
        if(outcome){
            return Result.success("登录成功");
        }
        return Result.error("邮箱或者密码错误");
    }

}
