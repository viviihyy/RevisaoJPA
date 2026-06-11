package com.weg.EquipamentoSetor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.weg.EquipamentoSetor.model.Equipamento;

public interface EquipamentoRepository extends JpaRepository<Equipamento, Long>{
    
}
