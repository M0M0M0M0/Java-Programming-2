package com.example.demo.controller;

import com.example.demo.dto.PlayerReportDto;
import com.example.demo.entity.Player;
import com.example.demo.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/player")
public class PlayerController {
    @Autowired
    private PlayerService playerService;
    @GetMapping
    public List<Player> getAllPlayer(){
        return playerService.displayAll();
    }
    @GetMapping("/report")
    public List<PlayerReportDto> getAllPlayerReport(){
        return playerService.getAllPlayerReport();
    }
    @GetMapping("/insert")
    public Player insertPlayer(@RequestBody Player player){
        return playerService.insertPlayer(player);
    }
    @GetMapping("/delete/{id}")
    public String deletePlayer(@PathVariable Long id){
        playerService.deletePlayer(id);
        return "Delete player successfully";
    }
    @GetMapping("/top-10")
    public List<Player> displayTop10(){
        return playerService.displayTop10();
    }
    @GetMapping("/find/{name}")
    public List<Player> getAllPlayerByName(@PathVariable String name){
        return playerService.displayAllPlayerByName(name);
    }
}
