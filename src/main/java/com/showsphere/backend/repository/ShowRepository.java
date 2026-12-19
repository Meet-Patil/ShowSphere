package com.showsphere.backend.repository;

import com.showsphere.backend.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShowRepository  extends JpaRepository<Show,Long> {
    List<Show> findByMovieId (Long id);
    List<Show> findByScreenId (Long id);
    List<Show> findByMovieIdAndScreenId (Long movieId,Long screenId);
}
