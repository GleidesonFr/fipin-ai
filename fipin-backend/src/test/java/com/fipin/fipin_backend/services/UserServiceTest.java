package com.fipin.fipin_backend.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.fipin.fipin_backend.data.UsersDTO;
import com.fipin.fipin_backend.errors.UserNotFoundException;
import com.fipin.fipin_backend.models.UsersModel;
import com.fipin.fipin_backend.repositories.UsersRepository;


@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    
    @Mock
    private UsersRepository usersRepository;

    @InjectMocks
    private UserService userService;

    @Test
    public void shouldCreateUserSucessfully() {
        UsersDTO usersDTO = new UsersDTO(null, "Gleideson", "teste@teste.com", "12345678", null, 3, null, null, null, null, null);

        UsersModel user = new UsersModel(null, "Gleideson", "teste@teste.com", "12345678", null, 3, null, null, null, null, null, null);

        when(usersRepository.save(any(UsersModel.class))).thenReturn(user);

        UsersModel createdUser = userService.createUser(usersDTO);

        assertNotNull(createdUser);
        assertEquals("Gleideson", createdUser.getName());
    }

    @Test
    public void shouldCreateUserFailWhenUserAlreadyExists() {
        UsersDTO usersDTO = new UsersDTO(null, "Gleideson", "teste@teste.com", "12345678", null, 3, null, null, null, null, null);

        userService.createUser(usersDTO);
        try {
            userService.createUser(usersDTO);
        } catch (Exception e) {
            assertEquals("User already exists.", e.getMessage());
        }
    }

    @Test
    public void shouldFindUserByIdSucessfully() {
        UsersDTO usersDTO = new UsersDTO(null, "Gleideson", "teste@teste.com", "12345678", null, 3, null, null, null, null, null);
        userService.createUser(usersDTO);
        try {
            UsersModel foundUser = userService.findUserById(usersDTO.id());
            assertNotNull(foundUser);
            assertEquals("Gleideson", foundUser.getName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    public void shouldFindUserByIdFailWhenUserNotExists() {
        try {
            userService.findUserById(null);
        } catch (Exception e) {
            assertEquals("User not found.", e.getMessage());
        }
    }

    @Test
    public void shouldUpdateUserInfoSucessfully() {
        UsersDTO usersDTO = new UsersDTO(null, "Gleideson", "teste@teste.com", "12345678", null, 3, null, null, null, null, null);
        userService.createUser(usersDTO);
        try {
            UsersDTO updatedUserDTO = new UsersDTO(usersDTO.id(), "Gleideson Updated", "teste@teste.com", "12345678", null, 3, null, null, null, null, null);
            boolean isUpdated = userService.updateUserInfo(updatedUserDTO);
            assertEquals(true, isUpdated);
            UsersModel updatedUser = userService.findUserById(usersDTO.id());
            assertEquals("Gleideson Updated", updatedUser.getName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    public void shouldDeleteAUserSucessfully() {
        UsersDTO usersDTO = new UsersDTO(null, "Gleideson", "teste@teste.com", "12345678", null, 3, null, null, null, null, null);
        UsersModel user = new UsersModel(null, "Gleideson", "teste@teste.com", "12345678", null, 3, null, null, null, null, null, null);
        when(usersRepository.save(any(UsersModel.class))).thenReturn(user);
        UsersModel createdUser = userService.createUser(usersDTO);
        boolean isDeleted = userService.deleteUser(createdUser.getId());
        assertEquals(true, isDeleted);
    }

    @Test
    public void shouldDeleteAUserFailWhenUserNotExists() {
        UUID randomId = UUID.randomUUID();

        try{
            userService.deleteUser(randomId);
        }catch(UserNotFoundException e){
            assertEquals("User not found.", e.getMessage());
        }
    }
}
