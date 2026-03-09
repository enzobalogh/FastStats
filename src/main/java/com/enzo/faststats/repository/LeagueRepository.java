package com.enzo.faststats.repository;

import com.enzo.faststats.model.League;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeagueRepository extends JpaRepository<League, Long> {
}
