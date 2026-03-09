package com.enzo.faststats.repository;

import com.enzo.faststats.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamRepository extends JpaRepository<Team, Long> {
}
