package br.com.cursospringalura.buscadorfipe.service;

import java.text.Normalizer;

public class Normaliza {
    public String normalizar(String texto) {
        Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .replaceAll("[^a-z0-9\\s]", "");
        return texto;
    }
}
