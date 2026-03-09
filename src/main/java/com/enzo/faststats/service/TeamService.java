package com.enzo.faststats.service;

import com.enzo.faststats.model.Match;
import com.enzo.faststats.model.Team;
import com.enzo.faststats.repository.MatchRepository;
import com.enzo.faststats.repository.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class TeamService {

    private final TeamRepository teamRepository;

    public TeamService(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }

    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    public Team createMatch(Team team) {
        return teamRepository.save(team);
    }
}
