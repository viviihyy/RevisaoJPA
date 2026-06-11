package com.weg.EquipamentoSetor.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "equipamento")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Equipamento {
    
    private Long id;
    private String nome;
    private String descricao;
    private String numeroSerie;
    private BigDecimal valor;
    private String status;
    private Local
}
