package com.example.hellouserapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hellouserapp.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
