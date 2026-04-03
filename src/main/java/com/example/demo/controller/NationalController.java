package com.example.demo.controller;

import com.example.demo.entity.National;
import com.example.demo.repository.NationalRepository;
import com.example.demo.service.NationalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/national")
public class NationalController {
    @Autowired
    private NationalService nationalService;
    @GetMapping
    public List<National> getAllNational(){
        return nationalService.getAllNational();
    }
    @GetMapping("/insert")
    public National insertNational(@RequestBody National national){
        return nationalService.insertNational(national);
    }
    @GetMapping("/delete/{id}")
    public String deleteNational(@PathVariable Long id){
        nationalService.deleteNational(id);
        return "Delete national successfully";
    }
}
