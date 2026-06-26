package com.barbearia.barbe.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity //transforma a classe em uma tabela
@Table(name = "clientes") //o nome da tabela

public class Cliente{
    @Id //chave da pessoa na tabela
    @GeneratedValue(strategy = GenerationType.IDENTITY) //banco cria o id sozinho
    private Long id; //id único da pessoa

    //@NotBlank(message = "Nome é obrigatório"), resolver isso depois
    private String nome;
    private String telefone;
    private String email;
    

     public Cliente() {} //JPA só funciona com construtor vazio

    public Cliente(Long id, String nome, String telefone, String email){
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public Long getId(){
        return id;
    }

    public String getNome(){
        return nome;
    }

    public String getTelefone(){
        return telefone;
    }

    public String getEmail(){
        return email;
    }

    public void setId(Long id){
        this.id = id;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setTelefone(String telefone){
        this.telefone = telefone;
    }

    public void setEmail(String email){
        this.email = email;
    }
}