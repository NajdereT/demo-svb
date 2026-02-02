package com.example.demo.repository;

import com.example.demo.model.CarEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * The interface Car repository.
 */
@Repository
public interface CarRepository extends JpaRepository<CarEntity, String> {
}
