package hu.takeout.service;

import hu.takeout.pojo.Employee;
import org.springframework.stereotype.Service;

@Service
public interface EmployeeService {
    void addEmployee(Employee employee);

    void deleteEmployee(Integer id);

    void updateEmployee(Employee employee);

    Employee selectEmployee(Employee employee);

    Boolean adminLogin(String account, String password);
}
