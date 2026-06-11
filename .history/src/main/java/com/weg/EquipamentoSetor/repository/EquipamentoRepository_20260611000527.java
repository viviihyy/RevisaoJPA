package com.weg.EquipamentoSetor.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.weg.EquipamentoSetor.model.Equipamento;
import com.weg.EquipamentoSetor.projection.RelatorioProjection;

@Repository
public interface EquipamentoRepository extends JpaRepository<Equipamento, Long> {
    
    boolean existsByNumeroSerie(String numeroSerie);

    @Query(value = """
            SELECT  e.nome AS nomeEquipamento, 
                    e.valor AS valorEquipamento,
                    e.status AS statusEquipamento,
                    s.nome AS nomeSetor
            FROM equipamento e
            JOIN setor s ON s.id = e.setor_id
            """, nativeQuery = true)
    List<RelatorioProjection> relatorioEquipamento();

    @Query("SELECT e FROM Equipamento e WHERE e.setor.id = :setorId")
    List<Equipamento> findEquipamentoBySetorId(@Param("setorId") Long setorId);
}
