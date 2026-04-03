package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "Player")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PlayerId")
    private Long playerId;
    @Column(name = "PlayerName")
    private String playerName;
    @Column(name = "HighScore")
    private Integer highScore;
    @Column(name = "Level")
    private Integer level;

    @ManyToOne
    @JoinColumn(name = "NationalId")
    private National national;
}