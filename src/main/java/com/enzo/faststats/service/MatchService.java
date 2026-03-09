package com.enzo.faststats.service;

import com.enzo.faststats.model.League;
import com.enzo.faststats.model.Match;
import com.enzo.faststats.repository.LeagueRepository;
import com.enzo.faststats.repository.MatchRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class MatchService {
    private final MatchRepository matchRepository;

    public MatchService(MatchRepository matchRepository) {
        this.matchRepository = matchRepository;
    }

    public List<Match> getAllMatches() {
        return matchRepository.findAll();
    }

    public Match createMatch(Match match) {
        return matchRepository.save(match);
    }
}
