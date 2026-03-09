package com.enzo.faststats.service;

import com.enzo.faststats.model.Match;
import com.enzo.faststats.model.Player;
import com.enzo.faststats.repository.MatchRepository;
import com.enzo.faststats.repository.PlayerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class PlayerService {

    private final PlayerRepository playerRepository;

    public PlayerService(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    public List<Player> getAllPlayers() {
        return playerRepository.findAll();
    }

    public Player createPlayer(Player player) {
        return playerRepository.save(player);
    }
}
