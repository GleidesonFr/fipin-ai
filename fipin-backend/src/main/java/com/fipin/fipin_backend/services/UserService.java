package com.fipin.fipin_backend.services;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fipin.fipin_backend.data.UsersDTO;
import com.fipin.fipin_backend.errors.UserAlreadyExistsException;
import com.fipin.fipin_backend.errors.UserNotFoundException;
import com.fipin.fipin_backend.models.UsersModel;
import com.fipin.fipin_backend.repositories.UsersRepository;

@Service
public class UserService {
    
    @Autowired
    private UsersRepository usersRepository;

    public UsersModel createUser(UsersDTO usersDTO){
        if(usersRepository.existsById(usersDTO.id())){
            throw new UserAlreadyExistsException();   
        }else{
            UsersModel userModel = new UsersModel();
            userModel.setName(usersDTO.name());
            userModel.setEmail(usersDTO.email());
            userModel.setHashPassword(usersDTO.hashPassword());
            userModel.setCourses(usersDTO.courses());
            userModel.setSemester(usersDTO.semester());
            userModel.setCreated_at(usersDTO.created_at());
            userModel.setUpdate_at(usersDTO.updated_at());
            userModel.setGrades(usersDTO.grades());
            userModel.setEvents(usersDTO.events());
            userModel.setSigaaScrapingLogs(usersDTO.sigaaScrapingLogs());
            return usersRepository.save(userModel);
        }
    }

    public UsersModel findUserById(UUID id){
        UsersModel usersModel = usersRepository.findById(id)
        .orElseThrow(() -> new UserNotFoundException());
        return usersModel;
    }

    public boolean updateUserInfo(UsersDTO usersDTO){
            UsersModel userModel = usersRepository.findById(usersDTO.id())
            .orElseThrow(() -> new UserNotFoundException());
            userModel.setName(usersDTO.name());
            userModel.setEmail(usersDTO.email());
            userModel.setHashPassword(usersDTO.hashPassword());
            userModel.setCourses(usersDTO.courses());
            userModel.setSemester(usersDTO.semester());
            userModel.setCreated_at(usersDTO.created_at());
            userModel.setUpdate_at(usersDTO.updated_at());
            userModel.setGrades(usersDTO.grades());
            userModel.setEvents(usersDTO.events());
            userModel.setSigaaScrapingLogs(usersDTO.sigaaScrapingLogs());
            usersRepository.save(userModel);
            return true;
    }

    public boolean deleteUser(UUID id){
        try{
            usersRepository.deleteById(id);
        }catch(Exception e){
            throw new UserNotFoundException();
        }
        return true;
    }
}
