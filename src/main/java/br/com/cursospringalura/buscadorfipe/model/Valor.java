package br.com.cursospringalura.buscadorfipe.model;

import com.fasterxml.jackson.annotation.JsonAlias;

public record Valor(@JsonAlias("Valor")  String valor, @JsonAlias("Marca") String marca, @JsonAlias("Modelo") String modelo, @JsonAlias("AnoModelo") String ano, @JsonAlias("CodigoFipe")  String codigoFipe) {
    @Override
    public String toString() {
        return "Marca: " + marca +
                "\nValor: " + valor +
                "\nModelo: " + modelo +
                "\nAno: " + ano +
                "\nCodigo Fipe: " + codigoFipe ;
    }
}
