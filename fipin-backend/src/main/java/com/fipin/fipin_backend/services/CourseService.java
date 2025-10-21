package com.fipin.fipin_backend.services;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fipin.fipin_backend.data.CoursesDTO;
import com.fipin.fipin_backend.errors.CourseAlreadyExistsException;
import com.fipin.fipin_backend.errors.CourseNotFoundException;
import com.fipin.fipin_backend.models.CoursesModel;
import com.fipin.fipin_backend.repositories.CoursesRepository;

@Service
public class CourseService {
    
    @Autowired
    private CoursesRepository coursesRepository;

    public List<CoursesModel> findAllCourses(){
        return coursesRepository.findAll();
    }

    public CoursesModel findById(UUID id){
        return coursesRepository.findById(id).orElseThrow(() -> new CourseNotFoundException());
    }

    public CoursesModel createCourse(CoursesDTO coursesDTO){
        if(coursesRepository.existsById(coursesDTO.id())){
            throw new CourseAlreadyExistsException();
        }else{
            CoursesModel coursesModel = new CoursesModel();
            coursesModel.setAcronym(coursesDTO.acronym());
            coursesModel.setCreated_at(coursesDTO.created_at());
            coursesModel.setDisciplines(coursesDTO.disciplines());
            coursesModel.setName(coursesDTO.name());
            coursesModel.setUpdated_at(coursesDTO.updated_at());
            return coursesRepository.save(coursesModel);
        }
    }

    public CoursesModel updateCourseInfo(UUID id,CoursesDTO coursesDTO){
        CoursesModel coursesModel = coursesRepository.findById(id)
        .orElseThrow(() -> new CourseNotFoundException());
        coursesModel.setAcronym(coursesDTO.acronym());
        coursesModel.setCreated_at(coursesDTO.created_at());
        coursesModel.setDisciplines(coursesDTO.disciplines());
        coursesModel.setName(coursesDTO.name());
        coursesModel.setUpdated_at(coursesDTO.updated_at());
        return coursesRepository.saveAndFlush(coursesModel);
    }

    public boolean deleteCourse(UUID id){
        try{
           coursesRepository.deleteById(id);
        }catch(Exception e){
            throw new CourseNotFoundException();
        }
        return true;
    } 
}
