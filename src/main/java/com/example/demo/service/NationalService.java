package com.example.demo.service;

import com.example.demo.entity.National;
import com.example.demo.repository.NationalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NationalService {
    @Autowired
    private NationalRepository nationalRepository;
    public National insertNational(National national){
        return nationalRepository.save(national);
    }
    public void deleteNational(Long id){
        if(!nationalRepository.existsById(id)){
            throw new RuntimeException("National not found");
        }
        nationalRepository.deleteById(id);
    }
    public List<National> getAllNational(){
        return nationalRepository.findAll();
    }

}
