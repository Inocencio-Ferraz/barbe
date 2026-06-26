package com.barbearia.barbe.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "barbeiros")

public class Barbeiro {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String nome;
private String especialidade;

public Barbeiro(){}

public Barbeiro(Long id, String nome, String especialidade){
    this.id = id;
    this.nome = nome;
    this.especialidade = especialidade;
}

public Long getId(){
    return id;
}

public String getNome(){
    return nome;
}

public String getEspecialidade(){
    return especialidade;
}

public void setId(Long id){
    this.id = id;
}

public void setNome(String nome){
    this.nome = nome;
}

public void setEspecialidade(String especialidade){
    this.especialidade = especialidade;
}
}
