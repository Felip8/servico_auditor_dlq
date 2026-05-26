package com.example.demo.infrastructure.adapters.out.database.repository;

import com.example.demo.infrastructure.adapters.out.database.entity.AuditoriaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditoriaJpaRepository extends JpaRepository<AuditoriaEntity, String> {
}