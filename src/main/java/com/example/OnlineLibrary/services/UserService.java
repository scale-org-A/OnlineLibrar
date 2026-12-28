package com.example.OnlineLibrary.services;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;


public interface UserService extends UserDetailsService {
    boolean existsByUsername(String username);
}
