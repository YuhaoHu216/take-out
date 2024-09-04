package hu.takeout.service.impl;

import hu.takeout.mapper.EmployeeMapper;
import hu.takeout.pojo.Employee;
import hu.takeout.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeMapper employeeMapper;

    @Override
    public void addEmployee(Employee employee) {
        employeeMapper.insertEmployee(employee);
    }

    @Override
    public void deleteEmployee(Integer id) {
        employeeMapper.deleteEmployeeById(id);
    }

    @Override
    public void updateEmployee(Employee employee) {
        employeeMapper.updateEmployee(employee);
    }

    @Override
    public Employee selectEmployee(Employee employee) {
        Employee e = employeeMapper.selectEmployee(employee);
        return e;
    }

    @Override
    public Boolean adminLogin(String account, String password) {
        String password1 = employeeMapper.adminLogin(account);
        if(password1.equals(password)){
            return true;
        }
        return false;
    }
}
