package com.showsphere.backend.repository;

import com.showsphere.backend.entity.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TheatreRepository extends JpaRepository<Theatre,Long> {
    List<Theatre> findByCityIgnoreCase(String city);
    List<Theatre> findByNameContainingIgnoreCase(String name);
}
