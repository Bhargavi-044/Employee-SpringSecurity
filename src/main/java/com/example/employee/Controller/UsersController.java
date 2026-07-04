package com.example.employee.Controller;

import com.example.employee.Entity.Users;
import com.example.employee.Service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UsersController {
    @Autowired
    UsersService usersService;
    @PostMapping("/insert")
    public Users insert(@RequestBody Users users)
    {
        return usersService.insert(users);
    }
}
