package com.fipin.fipin_backend.services;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fipin.fipin_backend.data.GradesDTO;
import com.fipin.fipin_backend.errors.GradeNotFoundException;
import com.fipin.fipin_backend.models.GradesModel;
import com.fipin.fipin_backend.repositories.GradesRepository;

@Service
public class GradeService {

    @Autowired
    private GradesRepository gradesRepository;
    
    public List<GradesModel> findAllGradesByUser(UUID userId){
        return gradesRepository.findByUserId(userId);
    }

    public GradesModel insertGradeForUser(GradesDTO gradesDTO){
        GradesModel grades = new GradesModel();
        grades.setCreated_at(gradesDTO.created_at());
        grades.setSemester(gradesDTO.semester());
        grades.setUpdated_at(gradesDTO.updated_at());
        grades.setUser(gradesDTO.usersModel());
        return gradesRepository.save(grades);
    }

    public List<GradesModel> performanceBySemester(UUID userId, int semester){
        return gradesRepository.findByUserIdAndSemester(userId, semester);
    }

    public double calculateGeneralAverageByUser(UUID userId){
        return gradesRepository.findByUserId(userId).stream().mapToDouble(GradesModel::getGrade).average().orElse(0.0);
    }

    public GradesModel updateGrade(UUID id, GradesDTO gradesDTO) {
        GradesModel grade = gradesRepository.findById(id).orElseThrow(() -> new GradeNotFoundException());
        grade.setCreated_at(gradesDTO.created_at());
        grade.setGrade(gradesDTO.grade());
        grade.setSemester(gradesDTO.semester());
        grade.setUpdated_at(gradesDTO.updated_at());
        grade.setUser(grade.getUser());
        return gradesRepository.saveAndFlush(grade);
    }

    public void deleteGrade(UUID id) {
        gradesRepository.deleteById(id);
    }
}
