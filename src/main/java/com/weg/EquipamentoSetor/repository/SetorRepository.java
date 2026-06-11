package com.weg.EquipamentoSetor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.weg.EquipamentoSetor.model.Setor;

@Repository
public interface SetorRepository extends JpaRepository<Setor, Long> {
    
    boolean existsByNome(String nomeSetor);
}
