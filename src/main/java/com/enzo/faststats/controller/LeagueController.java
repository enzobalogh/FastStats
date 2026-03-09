package com.enzo.faststats.controller;

import com.enzo.faststats.model.League;
import com.enzo.faststats.service.LeagueService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leagues")
public class LeagueController {

    private final LeagueService leagueService;

    public LeagueController(LeagueService leagueService) {
        this.leagueService = leagueService;
    }

    @GetMapping
    public List<League> getAllLeagues() {
        return leagueService.getAllLeagues();
    }

    @PostMapping
    public League createLeague(@RequestBody League league) {
        return leagueService.saveLeague(league);
    }
}
