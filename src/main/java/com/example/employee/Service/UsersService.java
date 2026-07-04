package com.example.employee.Service;

import com.example.employee.Entity.Users;
import com.example.employee.Repository.UsersRepository;
import com.example.employee.UserDetails2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UsersService implements UserDetailsService {
    @Autowired
    UsersRepository usersRepository;
    public Users insert(Users users)
    {
        return usersRepository.save(users);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users users = usersRepository.findByName(username);
        return new UserDetails2(users) ;
    }
}
