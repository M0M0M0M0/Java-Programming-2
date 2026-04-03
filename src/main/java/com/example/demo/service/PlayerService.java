package com.example.demo.service;

import com.example.demo.dto.PlayerReportDto;
import com.example.demo.entity.Player;
import com.example.demo.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlayerService {
    @Autowired
    private PlayerRepository playerRepository;
    public Player insertPlayer(Player player){
        return playerRepository.save(player);
    }
    public void deletePlayer(Long id) {
        if (!playerRepository.existsById(id)) {
            throw new RuntimeException("Player not found");
        }
        playerRepository.deleteById(id);
    }
    public List<Player> displayAll(){
        return playerRepository.findAll();
    }
    public List<Player> displayAllPlayerByName(String name){
        return playerRepository.findByPlayerNameContainingIgnoreCase(name);
    }
    public List<Player> displayTop10(){
        return playerRepository.findTop10ByOrderByHighScoreDesc();
    }
    public List<PlayerReportDto> getAllPlayerReport(){
        List<Player> players = playerRepository.findAll();
        return players.stream().map(player -> new PlayerReportDto(
                player.getPlayerId(),
                player.getPlayerName(),
                player.getHighScore(),
                player.getLevel(),
                player.getNational() != null ? player.getNational().getNationalName() : null
        )).collect(Collectors.toList());
    }
}
