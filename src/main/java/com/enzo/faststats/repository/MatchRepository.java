package com.enzo.faststats.repository;

import com.enzo.faststats.model.Match;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatchRepository extends JpaRepository<Match, Long> {
}
