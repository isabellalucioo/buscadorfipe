package br.com.cursospringalura.buscadorfipe.model;

import com.fasterxml.jackson.annotation.JsonAlias;

import java.util.List;

public record ModelosResponse(@JsonAlias("modelos") List<Modelo> modelos) {
}
