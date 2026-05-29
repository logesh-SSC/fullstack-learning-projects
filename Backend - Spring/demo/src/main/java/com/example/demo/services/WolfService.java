package com.example.demo.services;

import org.springframework.stereotype.Service;

import com.example.demo.models.Wolf;
import com.example.demo.repository.WolfRepository;

@Service
public class WolfService {

    private final WolfRepository wolfRepository;

    public WolfService(WolfRepository wolfRepository) {
        this.wolfRepository = wolfRepository;
    }

    public void hunt(Wolf wolf) {
        wolfRepository.save(wolf);
        System.out.println("Wolf is hunting");
        }
    
}
