package com.fipin.fipin_backend.services;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.fipin.fipin_backend.data.CoursesDTO;
import com.fipin.fipin_backend.models.CoursesModel;
import com.fipin.fipin_backend.repositories.CoursesRepository;

@ExtendWith(MockitoExtension.class)
public class CourseServiceTest {
    
    @Mock
    private CoursesRepository coursesRepository;

    @InjectMocks
    private CourseService courseService;

    @Test
    public void shouldCreateCourse() {
        CoursesDTO coursesDTO = new CoursesDTO(null, "CS", "Computer Science", null, Instant.now(), null);
        CoursesModel coursesModel = new CoursesModel();
        coursesModel.setAcronym("CS");
        coursesModel.setName("Computer Science");
        coursesModel.setDisciplines(null);
        coursesModel.setCreated_at(Instant.now());
        coursesModel.setUpdated_at(null);
        when(coursesRepository.save(any(CoursesModel.class))).thenReturn(coursesModel);
        CoursesModel createdCourse = courseService.createCourse(coursesDTO);
        assert(createdCourse.getName().equals("Computer Science"));
    }


    @Test
    public void shouldFindCoursesById() {
        UUID id = UUID.randomUUID();
        CoursesDTO coursesDTO = new CoursesDTO(id, "CS", "Computer Science", null, Instant.now(), null);
        CoursesModel coursesModel = new CoursesModel();
        coursesModel.setId(id);
        coursesModel.setAcronym("CS");
        coursesModel.setName("Computer Science");
        coursesModel.setDisciplines(null);
        coursesModel.setCreated_at(Instant.now());
        coursesModel.setUpdated_at(null);
        when(coursesRepository.save(any(CoursesModel.class))).thenReturn(coursesModel);
        CoursesModel createdCourse = courseService.createCourse(coursesDTO);
        assert(createdCourse.getName().equals("Computer Science"));
        when(coursesRepository.findById(id)).thenReturn(Optional.of(coursesModel));
        CoursesModel foundCourse = courseService.findById(createdCourse.getId());
        assert(foundCourse.getName().equals("Computer Science"));
    }

    @Test
    public void shouldUpdateCourseInfo() {
        UUID id = UUID.randomUUID();
        CoursesDTO coursesDTO = new CoursesDTO(id, "CS", "Computer Science", null, Instant.now(), null);
        CoursesModel coursesModel = new CoursesModel();
        coursesModel.setId(id);
        coursesModel.setAcronym("CS");
        coursesModel.setName("Computer Science");
        coursesModel.setDisciplines(null);
        coursesModel.setCreated_at(Instant.now());
        coursesModel.setUpdated_at(null);
        when(coursesRepository.save(any(CoursesModel.class))).thenReturn(coursesModel);
        CoursesModel createdCourse = courseService.createCourse(coursesDTO);
        assert(createdCourse.getName().equals("Computer Science"));
        when(coursesRepository.findById(id)).thenReturn(Optional.of(coursesModel));
        CoursesDTO updatedCoursesDTO = new CoursesDTO(id, "CS2", "Computer", coursesModel.getCreated_at(), Instant.now(), null);
        when(coursesRepository.saveAndFlush(any(CoursesModel.class))).thenReturn(coursesModel);
        CoursesModel updatedCourse = courseService.updateCourseInfo(createdCourse.getId(), updatedCoursesDTO);
        assert(updatedCourse.getAcronym().equals("Computer"));
    }

    @Test
    public void shouldDeleteCourse() {
        UUID id = UUID.randomUUID();
        CoursesDTO coursesDTO = new CoursesDTO(id, "CS", "Computer Science", null, null, null);
        CoursesModel coursesModel = new CoursesModel();
        coursesModel.setId(id);
        coursesModel.setAcronym("CS");
        coursesModel.setName("Computer Science");
        coursesModel.setDisciplines(null);
        coursesModel.setCreated_at(Instant.now());
        coursesModel.setUpdated_at(null);
        when(coursesRepository.save(any(CoursesModel.class))).thenReturn(coursesModel);
        CoursesModel createdCourse = courseService.createCourse(coursesDTO);
        assert(createdCourse.getName().equals("Computer Science"));
        courseService.deleteCourse(createdCourse.getId());
        Boolean test = courseService.deleteCourse(createdCourse.getId());
        assertTrue(test == true);
    }
}
