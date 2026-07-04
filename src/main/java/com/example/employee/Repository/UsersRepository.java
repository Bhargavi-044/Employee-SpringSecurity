package com.example.employee.Repository;

import com.example.employee.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepository extends JpaRepository<Users,Long>
{

    Users findByName(String username);
}
