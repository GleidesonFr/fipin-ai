package com.fipin.fipin_backend.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fipin.fipin_backend.errors.UserNotFoundException;
import com.fipin.fipin_backend.models.UsersModel;
import com.fipin.fipin_backend.repositories.UsersRepository;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    
    @Autowired
    private final UsersRepository usersRepository;

    public CustomUserDetailsService(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
        UsersModel user = usersRepository.findByEmail(email).orElseThrow(() -> new UserNotFoundException());
        return user;
    }
}
