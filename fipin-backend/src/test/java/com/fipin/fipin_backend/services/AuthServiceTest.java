package com.fipin.fipin_backend.services;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.fipin.fipin_backend.data.LoginDTO;
import com.fipin.fipin_backend.data.LoginResponseDTO;
import com.fipin.fipin_backend.data.UsersDTO;
import com.fipin.fipin_backend.errors.UserOrPasswordInvalidException;
import com.fipin.fipin_backend.models.UsersModel;
import com.fipin.fipin_backend.repositories.UsersRepository;

@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {
    
    @Mock
    private UsersRepository usersRepository;

    @Mock
    private JwtService jwtService;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthService authService;

    @InjectMocks
    private UserService userService;
    
    @Test
    public void shouldLoginUserSucessfully() {
        UsersDTO usersDTO = new UsersDTO(null, "Gleideson", "teste@teste.com", "12345678", null,3, null, null, null, null, null);
        UsersModel user = new UsersModel(null, "Gleideson", "teste@teste.com", "12345678", null, 3, null, null, null, null, null, null);
        when(usersRepository.save(any(UsersModel.class))).thenReturn(user);
        UsersModel createdUser = userService.createUser(usersDTO);
        LoginDTO loginDTO = new LoginDTO("teste@teste.com", "12345678");
        when(usersRepository.findByEmail(loginDTO.email())).thenReturn(Optional.of(createdUser));
        when(passwordEncoder.matches(loginDTO.password(), createdUser.getHashPassword())).thenReturn(true);
        when(jwtService.generateToken(createdUser)).thenReturn("tokenteste123");
        LoginResponseDTO loginResponse = authService.login(loginDTO);
        assert(loginResponse.token().equals("tokenteste123"));
        assert(loginResponse.name().equals("Gleideson"));
        assert(loginResponse.email().equals("teste@teste.com"));
    }

    @Test
    public void shouldLoginUserFailWhenUserNotExists() {
        LoginDTO loginDTO = new LoginDTO("teste@teste.com", "12345678");
        when(usersRepository.findByEmail(loginDTO.email())).thenReturn(Optional.empty());
        try{
            authService.login(loginDTO);
        } catch (Exception e) {
            assert(e instanceof UserOrPasswordInvalidException);
        }
    }

    @Test
    public void shouldLoginUserFailWhenPasswordIsInvalid() {
        UsersDTO usersDTO = new UsersDTO(null, "Gleideson", "teste@teste.com", "12345678", null,3, null, null, null, null, null);
        UsersModel user = new UsersModel(null, "Gleideson", "teste@teste.com", "12345678", null, 3, null, null, null, null, null, null);
        when(usersRepository.save(any(UsersModel.class))).thenReturn(user);
        UsersModel createdUser = userService.createUser(usersDTO);
        LoginDTO loginDTO = new LoginDTO("teste@teste.com", "12345678etrehb");
        when(usersRepository.findByEmail(loginDTO.email())).thenReturn(Optional.of(createdUser));
        when(passwordEncoder.matches(loginDTO.password(), createdUser.getHashPassword())).thenReturn(false);
        try{
            authService.login(loginDTO);
        } catch (Exception e) {
            assert(e instanceof UserOrPasswordInvalidException);
        }
    }
}
