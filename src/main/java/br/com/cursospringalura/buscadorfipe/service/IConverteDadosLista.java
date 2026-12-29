package br.com.cursospringalura.buscadorfipe.service;

import java.util.List;

public interface IConverteDadosLista {
    public <T> List<T> obterDados(String json, Class<T> classe);
}
