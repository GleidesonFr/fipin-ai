package com.fipin.fipin_backend.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fipin.fipin_backend.models.GradesModel;
import java.util.List;


@Repository
public interface GradesRepository extends JpaRepository<GradesModel, UUID>{
    List<GradesModel> findByUserId(UUID userId);

    List<GradesModel> findByUserIdAndSemester(UUID userId, int semester);
}
