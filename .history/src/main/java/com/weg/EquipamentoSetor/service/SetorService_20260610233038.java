package com.weg.EquipamentoSetor.service;

import org.springframework.stereotype.Service;

import com.weg.EquipamentoSetor.repository.SetorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SetorService {
    
    private final SetorRepository setorRepository;
    ppublic SetorRepository getSetorRepository() {
        return setorRepository;
    } 
}
