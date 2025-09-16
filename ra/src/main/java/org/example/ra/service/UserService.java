package org.example.ra.service;

import org.example.ra.model.entity.User;

public interface UserService {

    User register(User userRequest, String roleName);
    User findByUsername(String username);
}
