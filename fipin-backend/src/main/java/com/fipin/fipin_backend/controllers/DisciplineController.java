package com.fipin.fipin_backend.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fipin.fipin_backend.data.DisciplinesDTO;
import com.fipin.fipin_backend.models.DisciplinesModel;
import com.fipin.fipin_backend.services.DisciplineService;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
@RequestMapping("/api/disciplines")
public class DisciplineController {

    @Autowired
    private DisciplineService disciplineService;
    
    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<DisciplinesModel>> getAllDisciplines(@PathVariable UUID id) {
        List<DisciplinesModel> disciplines = disciplineService.findAllDisciplinesByCourse(id);
        return new ResponseEntity<>(disciplines, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisciplinesModel> getDiscipline(@PathVariable UUID id) {
        DisciplinesModel discipline = disciplineService.findDiscipline(id);
        return new ResponseEntity<>(discipline, HttpStatus.OK);
    }

    @PostMapping("/")
    public ResponseEntity<DisciplinesModel> createDiscipline(@RequestBody DisciplinesDTO disciplinesDTO) {
        DisciplinesModel discipline = disciplineService.createDiscipline(disciplinesDTO);
        return new ResponseEntity<>(discipline, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DisciplinesModel> updateDiscipline(@PathVariable UUID id, @RequestBody DisciplinesDTO disciplinesDTO) {
        DisciplinesModel discipline = disciplineService.updateDiscipline(id, disciplinesDTO);
        return new ResponseEntity<>(discipline, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteDiscipline(@PathVariable UUID id){
        disciplineService.deleteDiscipline(id);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }
}
