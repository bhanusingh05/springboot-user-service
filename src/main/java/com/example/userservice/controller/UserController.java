package com.example.userservice.controller;

import com.example.userservice.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final List<User> users = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public UserController() {
        users.add(new User(nextId.getAndIncrement(), "Alice", "alice@example.com"));
        users.add(new User(nextId.getAndIncrement(), "Bob", "bob@example.com"));
    }

    @GetMapping
    public List<User> listUsers() {
        return users;
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return users.stream().filter(user -> user.getId().equals(id)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User createUser(@RequestBody User user) {
        User created = new User(nextId.getAndIncrement(), user.getName(), user.getEmail());
        users.add(created);
        return created;
    }
}
