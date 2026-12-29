package br.com.cursospringalura.buscadorfipe.principal;

import br.com.cursospringalura.buscadorfipe.model.Dados;
import br.com.cursospringalura.buscadorfipe.model.Modelos;
import br.com.cursospringalura.buscadorfipe.model.Veiculo;
import br.com.cursospringalura.buscadorfipe.service.ConsumoApi;
import br.com.cursospringalura.buscadorfipe.service.ConverteDados;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Principal {
    private Scanner leitura = new Scanner(System.in);
    private final String URL_BASE = "https://parallelum.com.br/fipe/api/v1/";
    private final ConsumoApi consumoApi = new ConsumoApi();
    private ConverteDados  conversor = new ConverteDados();

    public void exibeMenu(){
        var menu = """
                **** OPÇÕES ****
                Carro
                Moto
                Caminhão
                
                Digite uma das opções para consulta:
                """;

        System.out.println(menu);
        var opcao = leitura.nextLine();
        String endereco;

        if (opcao.toLowerCase().contains("carr")) {
            endereco = URL_BASE + "carros/marcas";
        } else if (opcao.toLowerCase().contains("mot")) {
            endereco = URL_BASE + "motos/marcas";
        } else {
            endereco = URL_BASE + "caminhoes/marcas";
        }

        var json = consumoApi.obterDados(endereco);
        System.out.println(json);

        var marcas = conversor.obterLista(json, Dados.class);
        marcas.stream()
                .sorted(Comparator.comparing(Dados::codigo))
                .forEach(System.out::println);

        System.out.println("Informe o código da marca para consulta:");
        var codigoMarca = leitura.nextLine();

        endereco = endereco + "/" + codigoMarca + "/modelos";
        json = consumoApi.obterDados(endereco);

        var modelosLista = conversor.obterDados(json, Modelos.class);
        System.out.println("Modelos dessa marca:");

        modelosLista.modelos().stream()
                .sorted(Comparator.comparing(Dados::codigo))
                .forEach(System.out::println);

        System.out.println("Digite um Trecho do nome do carro a ser buscado:");
        var trechoNomeDoCarro = leitura.nextLine();

        List<Dados> modelosFiltrados =  modelosLista.modelos().stream()
                .filter(m -> m.nome().toLowerCase().contains(trechoNomeDoCarro.toLowerCase()))
                .collect(Collectors.toList());
        System.out.println("Você quis dizer?:");
        modelosFiltrados.forEach(System.out::println);
        System.out.println("Digite o código do modelo:");

        var codigoModelo = leitura.nextLine();
        endereco = endereco  + "/" + codigoModelo + "/anos";
        json = consumoApi.obterDados(endereco);

        List<Dados> anos = conversor.obterLista(json, Dados.class);
        System.out.println("Anos desse modelo:");
        List<Veiculo> veiculos = new ArrayList<>();

        for (int i = 0; i < anos.size(); i++) {
            var enderecoAnos = endereco + "/" + anos.get(i).codigo();
            json = consumoApi.obterDados(enderecoAnos);
            Veiculo veiculo = conversor.obterDados(json, Veiculo.class);
            veiculos.add(veiculo);
        }

        System.out.println("Todos os veículos com avaliações por ano: ");
        veiculos.forEach(System.out::println);

    }

}
