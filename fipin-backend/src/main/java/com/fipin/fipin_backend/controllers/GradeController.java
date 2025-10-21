package com.fipin.fipin_backend.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fipin.fipin_backend.data.GradesDTO;
import com.fipin.fipin_backend.models.GradesModel;
import com.fipin.fipin_backend.services.GradeService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/api/grades")
public class GradeController {
    
    @Autowired
    private GradeService gradeService;

    @PostMapping("/")
    public ResponseEntity<GradesModel> insertGrades(@RequestBody GradesDTO gradesDTO) {
        GradesModel grade = gradeService.insertGradeForUser(gradesDTO);
        return new ResponseEntity<>(grade, HttpStatus.CREATED);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<GradesModel>> getGradesByUser(@PathVariable UUID userId) {
        List<GradesModel> grades = gradeService.findAllGradesByUser(userId);
        return new ResponseEntity<>(grades, HttpStatus.OK);
    }

    @GetMapping("/user/{userId}/semester/{semester}")
    public ResponseEntity<List<GradesModel>> getGradesOfAUserBySemester(@PathVariable UUID userId, @PathVariable int semester) {
        List<GradesModel> grades = gradeService.performanceBySemester(userId, semester);
        return new ResponseEntity<>(grades, HttpStatus.OK);
    }

    @GetMapping("/user/{userId}/average")
    public ResponseEntity<Double> getAverage(@PathVariable UUID userId) {
        double average = gradeService.calculateGeneralAverageByUser(userId);
        return new ResponseEntity<>(average, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GradesModel> updateGrade(@PathVariable UUID id, @RequestBody GradesDTO gradesDTO) {
        GradesModel grade = gradeService.updateGrade(id, gradesDTO);
        return new ResponseEntity<>(grade, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteGrade(@PathVariable UUID id){
        gradeService.deleteGrade(id);
        return new ResponseEntity<>(true, HttpStatus.ACCEPTED);
    }
}
