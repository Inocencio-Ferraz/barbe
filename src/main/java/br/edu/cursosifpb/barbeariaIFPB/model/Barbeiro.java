package br.edu.cursosifpb.barbeariaIFPB.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Representa um barbeiro da barbearia")
@Entity
public class Barbeiro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único do barbeiro")
    private Long id;
    @Schema(description = "Nome do barbeiro")
    private String nome;
    @Schema(description = "Idade do barbeiro")
    private Integer idade;

    public Barbeiro(){}

    public Barbeiro(Long id, String nome, Integer idade){
        this.id = id;
        this.nome = nome;
        this.idade = idade;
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

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }
}
