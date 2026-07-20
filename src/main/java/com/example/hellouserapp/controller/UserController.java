package com.example.hellouserapp.controller;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.hellouserapp.entity.User;
import com.example.hellouserapp.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping
    public User save(@RequestBody User user){
        return service.saveUser(user);
    }

    @GetMapping
    public List<User> getAll(){
        return service.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getOne(@PathVariable Long id){
        return service.getUser(id);
    }

    @PutMapping("/{id}")
    public User update(@PathVariable Long id,@RequestBody User user){
        return service.updateUser(id,user);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        return service.deleteUser(id);
    }

}
