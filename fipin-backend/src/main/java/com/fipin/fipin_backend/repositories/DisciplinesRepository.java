package com.fipin.fipin_backend.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fipin.fipin_backend.models.CoursesModel;
import com.fipin.fipin_backend.models.DisciplinesModel;

@Repository
public interface DisciplinesRepository extends JpaRepository<DisciplinesModel, UUID>{
    List<DisciplinesModel> findByCourse(CoursesModel course);
}
