package com.example.employee.Service;

import com.example.employee.Entity.Employee;
import com.example.employee.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    EmployeeRepository employeeRepository;
    public Employee insert(Employee employee)
    {
        return employeeRepository.save(employee);
    }

    public List<Employee> fetch() {
        return employeeRepository.findAll();
    }

    public Employee fetchbyid(Long id)
    {
        return employeeRepository.findById(id).orElse(null);
    }

    public Employee update(Employee employee, Long id)
    {
        Employee e=employeeRepository.findById(id).orElse(null);
        e.setName(employee.getName());
        e.setRole(employee.getRole());
        e.setSalary(employee.getSalary());
        return employeeRepository.save(e);
    }

    public String delete(Long id)
    {
        employeeRepository.deleteById(id);
        return "Data deleted successfully";
    }
}
