package org.example.athena.service;


import org.example.athena.entity.User;

public interface UserService {
    User findByUsername(String username);
}