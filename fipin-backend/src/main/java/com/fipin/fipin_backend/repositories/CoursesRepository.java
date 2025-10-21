package com.fipin.fipin_backend.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fipin.fipin_backend.models.CoursesModel;

@Repository
public interface CoursesRepository extends JpaRepository<CoursesModel, UUID>{
    
}
