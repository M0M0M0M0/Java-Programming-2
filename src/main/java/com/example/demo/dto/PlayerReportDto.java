package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerReportDto {
    private Long playerId;
    private String playerName;
    private Integer highScore;
    private Integer level;
    private String nationalName;
}
