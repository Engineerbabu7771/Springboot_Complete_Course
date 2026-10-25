package com.example.jpademo;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserClassSpringBoot createUser(@RequestBody UserClassSpringBoot user){
        return this.userService.createUser(user);
    }

    @GetMapping
    public List<UserClassSpringBoot> getAllUsers(){
        return this.userService.getUsers();
    }
}
