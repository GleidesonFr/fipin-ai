package com.fipin.fipin_backend.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fipin.fipin_backend.data.CoursesDTO;
import com.fipin.fipin_backend.errors.CourseAlreadyExistsException;
import com.fipin.fipin_backend.errors.CourseNotFoundException;
import com.fipin.fipin_backend.models.CoursesModel;
import com.fipin.fipin_backend.services.CourseService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping("/api/courses")
public class CourseController {
    
    @Autowired
    private CourseService courseService;

    @GetMapping("/")
    public ResponseEntity<List<CoursesModel>> listAllCourses(){
        List<CoursesModel> courses = courseService.findAllCourses();
        return new ResponseEntity<>(courses, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CoursesModel> getCourse(@PathVariable UUID id) {
        try{
            CoursesModel course = courseService.findById(id);
            return new ResponseEntity<>(course, HttpStatus.OK);
        }catch(CourseNotFoundException e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/")
    public ResponseEntity<CoursesModel> createCourse(@RequestBody CoursesDTO coursesDTO) {
        try{
            CoursesModel course = courseService.createCourse(coursesDTO);
            return new ResponseEntity<>(course, HttpStatus.CREATED);
        }catch(CourseAlreadyExistsException e){
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<CoursesModel> updateCourse(@PathVariable UUID id, @RequestBody CoursesDTO coursesDTO) {
        try{
            CoursesModel courses = courseService.updateCourseInfo(id, coursesDTO);
            return new ResponseEntity<>(courses, HttpStatus.OK);
        }catch(CourseNotFoundException e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteCourse(@PathVariable UUID id){
        courseService.deleteCourse(id);
        return new ResponseEntity<>(true, HttpStatus.ACCEPTED);
    }
}
