package com.daviaugusto.ProjetoAws.entity;

import jakarta.persistence.*;

@Entity
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 32, nullable = false)
    private String nome;

    @Column(length = 24, nullable = false)
    private String modelo;

    @Column(length = 24, nullable = false)
    private String codigo;

    private Double preco;


    public Produto(Long id, String nome, String modelo, String codigo, Double preco) {
        this.id = id;
        this.nome = nome;
        this.modelo = modelo;
        this.codigo = codigo;
        this.preco = preco;
    }

    public Produto() {
    }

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

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }
}
