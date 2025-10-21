package com.fipin.fipin_backend.services;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fipin.fipin_backend.data.DisciplinesDTO;
import com.fipin.fipin_backend.errors.CourseNotFoundException;
import com.fipin.fipin_backend.errors.DisciplineAlreadyExistsException;
import com.fipin.fipin_backend.errors.DisciplineNotFoundException;
import com.fipin.fipin_backend.models.CoursesModel;
import com.fipin.fipin_backend.models.DisciplinesModel;
import com.fipin.fipin_backend.repositories.CoursesRepository;
import com.fipin.fipin_backend.repositories.DisciplinesRepository;

@Service
public class DisciplineService {

    @Autowired
    private DisciplinesRepository disciplinesRepository;

    @Autowired
    private CoursesRepository coursesRepository;
    
    public List<DisciplinesModel> findAllDisciplines(){
        return disciplinesRepository.findAll();
    }

    public List<DisciplinesModel> findAllDisciplinesByCourse(UUID courseId){
        CoursesModel course = coursesRepository.findById(courseId).orElseThrow(() -> new CourseNotFoundException());
        return disciplinesRepository.findByCourse(course);
    }

    public DisciplinesModel findDiscipline(UUID id){
        return disciplinesRepository.findById(id).orElseThrow(() -> new DisciplineNotFoundException());
    }

    public DisciplinesModel createDiscipline(DisciplinesDTO disciplinesDTO){
        if(disciplinesRepository.existsById(disciplinesDTO.id())){
            throw new DisciplineAlreadyExistsException();
        }else{
            DisciplinesModel disciplinesModel = new DisciplinesModel();
            disciplinesModel.setCode(disciplinesDTO.code());
            disciplinesModel.setCourse(disciplinesDTO.course());
            disciplinesModel.setCreated_at(disciplinesDTO.created_at());
            disciplinesModel.setName(disciplinesDTO.name());
            disciplinesModel.setUpdated_at(disciplinesDTO.updated_at());
            return disciplinesRepository.save(disciplinesModel);
        }
    }

    public DisciplinesModel updateDiscipline(UUID id, DisciplinesDTO disciplinesDTO){
            DisciplinesModel disciplinesModel = disciplinesRepository.findById(id)
            .orElseThrow(() -> new DisciplineNotFoundException());
            disciplinesModel.setCode(disciplinesDTO.code());
            disciplinesModel.setCourse(disciplinesDTO.course());
            disciplinesModel.setCreated_at(disciplinesDTO.created_at());
            disciplinesModel.setName(disciplinesDTO.name());
            disciplinesModel.setUpdated_at(disciplinesDTO.updated_at());
            return disciplinesRepository.saveAndFlush(disciplinesModel);
    }

    public void deleteDiscipline(UUID id){
        disciplinesRepository.deleteById(id);
    }


}
