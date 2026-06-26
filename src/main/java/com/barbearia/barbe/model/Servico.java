package com.barbearia.barbe.model;

public enum Servico{

    CORTE(10.0, 30),
    PINTURA(40.0, 60),
    BARBA(10.0, 30),
    SOBRANCELHA(5.0, 10),
    BARBATERAPIA(20.0, 30);

    private Double valor;
    private int duracao;

    Servico (Double valor, int duracao){
        this.valor = valor;
        this.duracao = duracao;
    }

    public Double getValor(){
        return valor;
    }

    public int getDuracao(){
        return duracao;
    }
}

