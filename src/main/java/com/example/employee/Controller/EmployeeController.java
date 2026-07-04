package com.example.employee.Controller;

import com.example.employee.Entity.Employee;
import com.example.employee.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController
{
    @Autowired
    EmployeeService employeeService;

    @PostMapping("/insert")
    public Employee insert(@RequestBody Employee employee)
    {
        return employeeService.insert(employee);
    }
    @GetMapping("/fetch")
    public List<Employee> fetch()
    {
        return employeeService.fetch();
    }
    @GetMapping("/fetch/{id}")
    public Employee fetchbyid(@PathVariable Long id)
    {
        return employeeService.fetchbyid(id);
    }
    @PutMapping("/update/{id}")
    public Employee update(@RequestBody Employee employee, @PathVariable Long id)
    {
        return employeeService.update(employee,id);
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id)
    {
        return employeeService.delete(id);
    }
}
