package com.example.hellouserapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.hellouserapp.entity.User;
import com.example.hellouserapp.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public User getUser(Long id) {
        return repository.findById(id).orElse(null);
    }

    public User saveUser(User user) {
        return repository.save(user);
    }

    public User updateUser(Long id, User user) {

        User old = repository.findById(id).orElse(null);

        if(old!=null){
            old.setName(user.getName());
            old.setEmail(user.getEmail());
            return repository.save(old);
        }

        return null;
    }

    public String deleteUser(Long id) {

        repository.deleteById(id);

        return "User Deleted Successfully";
    }

}