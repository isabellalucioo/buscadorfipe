package br.com.cursospringalura.buscadorfipe.service;

import java.util.List;

public interface IConverteDados {
    public <T> T obterDados(String json, Class<T> classe);
}
