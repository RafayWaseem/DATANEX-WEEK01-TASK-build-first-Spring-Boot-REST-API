package com.app.rafaywaseem.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.app.rafaywaseem.model.User;

@Service
public class UserService {

    private final List<User> users = new ArrayList<>();
    private Long nextId = 4L;

    public UserService() {
        users.add(new User(1L, "Rafay Waseem", "rafaywaseem123@gmail.com", 20));
        users.add(new User(2L, "Wasay Waseem", "wasaywaseem123@gmail.com", 17));
        users.add(new User(3L, "Ahmed Naeem", "ahmednaeem123@gmail.com", 15));
    }

    public List<User> getUsers() {
        return users;
    }

    public User getUserById(Long id) {
        return users.stream().filter(user -> user.getId().equals(id)).findFirst().orElse(null);
    }

    public User createUser(User user) {
        user.setId(nextId++);
        users.add(user);

        return user;
    }

    public User updateUser(Long id, User updatedUser) {
        User existingUser = getUserById(id);
        if (existingUser == null) {
            return null;
        }

        existingUser.setName(updatedUser.getName());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setAge(updatedUser.getAge());

        return existingUser;
    }

    public boolean deleteUser(Long id) {
        return users.removeIf(user -> user.getId().equals(id));
    }
}
