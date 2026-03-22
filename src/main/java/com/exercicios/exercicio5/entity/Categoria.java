package com.exercicios.exercicio5.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "tb_categoria")
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nome_categoria")
    private String nome;
    @Column(name = "descricao_categoria")
    private BigDecimal descricao;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getDescricao() {
        return descricao;
    }

    public void setDescricao(BigDecimal descricao) {
        this.descricao = descricao;
    }

    public Categoria() {
    }

    public Categoria(Long id, String nome, BigDecimal descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
    }
}
