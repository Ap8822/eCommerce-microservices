package com.app.ecom;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private List<User> userList=  new ArrayList<>();
    private Long nextId = 1L;

    public List<User> fetchUsers() {
        return userList;
    }

    public void addUsers(User user) {
        user.setId(nextId++);
        userList.add(user);
    }



    public Optional<User> findById(Long id) {
        return userList.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst();
    }

    public boolean updateUserById(Long id, User updatedUser) {
        return userList.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .map(existingUser -> {
                    existingUser.setFirstName(updatedUser.getFirstName());
                    existingUser.setLastName(updatedUser.getLastName());
                    return true;
                }).orElse(false);
    }
}
