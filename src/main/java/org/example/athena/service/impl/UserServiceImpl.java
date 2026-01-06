package org.example.athena.service.impl;


import lombok.RequiredArgsConstructor;
import org.example.athena.entity.User;
import org.example.athena.repository.UserRepository;
import org.example.athena.service.UserService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
