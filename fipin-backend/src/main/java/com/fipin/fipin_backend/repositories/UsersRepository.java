package com.fipin.fipin_backend.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fipin.fipin_backend.models.UsersModel;

@Repository
public interface UsersRepository extends JpaRepository<UsersModel, UUID> {
    public Optional<UsersModel> findByEmail(String email);
}
