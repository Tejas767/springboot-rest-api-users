package com.tka.SpringbootRESTApiTka.controller;


import com.tka.SpringbootRESTApiTka.model.User;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private List<User> userlist = new ArrayList<>();


    @GetMapping("/allusers")
    public List<User> getAllUsers() {
        return userlist;
    }

    @PostMapping
    public String adduser(@RequestBody User user) {
        userlist.add(user);
        return "User Added Successfully";
    }


    // GET user by id
    @GetMapping("/{id}")
    public User getUserById(@PathVariable int id) {
        return userlist.stream()
                .filter(u -> u.getId() == id)
                .findFirst()
                .orElse(null);


    }


    // DELETE user by id
    @DeleteMapping("/{id}")
    public String deleteUserById(@PathVariable int id) {
        boolean removed = userlist.removeIf(u -> u.getId() == id);

        if (removed) {
            return "User deleted successfully";
        } else {
            return "User not found";
        }
    }


    // UPDATE user by id
    @PutMapping("/{id}")
    public String updateUserById(@PathVariable int id, @RequestBody User updatedUser) {
        for (User user : userlist) {
            if (user.getId() == id) {
                user.setName(updatedUser.getName());
                return "User updated successfully";
            }
        }
        return "User not found";
    }


}



