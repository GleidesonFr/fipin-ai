package com.fipin.fipin_backend.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.fipin.fipin_backend.data.LoginDTO;
import com.fipin.fipin_backend.data.LoginResponseDTO;
import com.fipin.fipin_backend.errors.UserOrPasswordInvalidException;
import com.fipin.fipin_backend.models.UsersModel;
import com.fipin.fipin_backend.repositories.UsersRepository;

@Service
public class AuthService {
    
    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    public LoginResponseDTO login(LoginDTO loginDTO){
        UsersModel usersModel = usersRepository.findByEmail(loginDTO.email())
        .orElseThrow(() -> new UserOrPasswordInvalidException());

        if(!passwordEncoder.matches(loginDTO.password(), usersModel.getHashPassword())){
            throw new UserOrPasswordInvalidException();
        }

        String token = jwtService.generateToken(usersModel);

        return new LoginResponseDTO(token, usersModel.getName(), usersModel.getEmail(), usersModel.getId());
    }
}
