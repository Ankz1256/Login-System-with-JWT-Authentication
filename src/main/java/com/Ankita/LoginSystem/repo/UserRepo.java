package com.Ankita.LoginSystem.repo;

import com.Ankita.LoginSystem.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository <Users, Integer> {

    Users findByUsername(String username);
}
