package org.example.ra.service;

import org.example.ra.model.entity.Role;
import org.example.ra.model.entity.User;
import org.example.ra.repo.RoleRepository;
import org.example.ra.repo.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class UserServiceImpl implements UserService {
    @Autowired private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public User register(User userRequest, String roleName) {
        if (userRepository.existsByUsername(userRequest.getUsername())) {
            throw new RuntimeException("Username already exists!");
        }
        userRequest.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        userRequest.setStatus(true);

        Role role = roleRepository.findByRole(roleName)
                .orElseThrow(() -> new RuntimeException("Role not found"));
        userRequest.setRoles(Set.of(role));

        return userRepository.save(userRequest);
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }
}
