package com.showsphere.backend.repository;

import com.showsphere.backend.entity.Screen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScreenRepository  extends JpaRepository<Screen,Long> {
        List<Screen> findByTheatreId(Long theatreId);

        List<Screen> findByTheatreIdAndNameIgnoreCase(Long theatreId, String name);

}
