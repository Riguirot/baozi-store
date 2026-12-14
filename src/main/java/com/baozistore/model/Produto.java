package com.baozistore.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;

    /** Disponibilidade para venda (não é quantidade física). */
    @Column(nullable = false)
    private Boolean estoque;

    // Construtor vazio exigido pelo JPA
    protected Produto() {
    }

    public Produto(String nome, BigDecimal preco, Boolean estoque) {
        atualizar(nome, preco, estoque);
    }

    public void atualizar(String nome, BigDecimal preco, Boolean estoque) {
        this.nome = nome;
        // A validação já limita a duas casas; aqui só padroniza (8 vira 8.00)
        this.preco = preco.setScale(2, RoundingMode.UNNECESSARY);
        this.estoque = estoque;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public Boolean getEstoque() {
        return estoque;
    }
}
