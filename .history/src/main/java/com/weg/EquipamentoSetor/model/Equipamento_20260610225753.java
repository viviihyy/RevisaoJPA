package com.weg.EquipamentoSetor.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String descricao;

    @Column(name = "numero_serie", nullable = false)
    private String numeroSerie;

    @Column(nullable = false)
    private BigDecimal valor;

    @Column(nullable = false)
    private String status;

    @Column(name = "data_aquisicao", nullable = false)
    private LocalDate dataAquisicao;

    @ManyToOne
    @JoinColumn(name = "setor_id")
    private Setor setor;

    public Equipamento(String nome, String descricao, String numeroSerie, BigDecimal valor, String status) {
        this.nome = nome;
        this.descricao = descricao;
        this.numeroSerie = numeroSerie;
        this.valor = valor;
        this.status = status;
    }
}
