package com.projeto.cruduser.controller;

import com.projeto.cruduser.model.User;
import com.projeto.cruduser.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<User> listing(){
        return userRepository.findAll();
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }

    @GetMapping("/{id}")
    public User findById(@PathVariable UUID id) {
        return userRepository.findById(id).orElse(null);
    }

    @GetMapping("/{id}")
    public User updateUser(@PathVariable UUID id, @RequestBody User userUpdated) {
    return userRepository.findById(id).map(user -> {
        user.setName(userUpdated.getName());
        user.setEmail(userUpdated.getEmail());
        return userRepository.save(user);
    }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable UUID id) {
        userRepository.deleteById(id);
    }

}
