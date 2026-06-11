package com.weg.EquipamentoSetor.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "setor")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Setor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String localizacao;

    @OneToMany(mappedBy = "setor")
    private List<Equipamento> equipamentos = new ArrayList<>();

    public Setor(String nome, String localizacao) {
        this.nome = nome;
        this.localizacao = localizacao;
    }
}
