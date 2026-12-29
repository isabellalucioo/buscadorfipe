package br.com.cursospringalura.buscadorfipe.model;

import com.fasterxml.jackson.annotation.JsonAlias;

public record Modelo(@JsonAlias("codigo") String codigo, @JsonAlias("nome") String nome) {
    @Override
    public String toString() {
        if (codigo.length() == 2) {
            return "Código: " + codigo + "---" +
                    "Marca: " + nome ;
        }else {
            return "Código: " + codigo + "--" +
                    "Modelo: " + nome ;
        }
    }
}
