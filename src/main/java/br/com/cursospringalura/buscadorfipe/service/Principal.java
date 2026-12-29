package br.com.cursospringalura.buscadorfipe.service;

import br.com.cursospringalura.buscadorfipe.model.Anos;
import br.com.cursospringalura.buscadorfipe.model.Marca;
import br.com.cursospringalura.buscadorfipe.model.ModelosResponse;
import br.com.cursospringalura.buscadorfipe.model.Valor;
import tools.jackson.databind.exc.MismatchedInputException;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
    public void exibeMenu() {
        ConsumoApi consumoApi = new ConsumoApi();
        Scanner scanner = new Scanner(System.in);
        ConverteDadosLista converteDadosLista = new ConverteDadosLista();
        ConverteDados converteDados = new ConverteDados();
        Normaliza normaliza = new Normaliza();

        System.out.println("---Buscador Fipe---");
        var msgMenu = """
                Digite algmas dessas opções:
                - Carros
                - Motos
                - Caminhões
                """;
        System.out.println(msgMenu);
        List<Marca> marcas = new ArrayList<>();
        ModelosResponse modelosResponse = null;
        List<Anos> anos;
        Valor dadosValor;

        //BuscarTipo----------------------------------------------------------------------------------------------------
        String tipoVeiculo = "";
        while (tipoVeiculo.equals("")) {
            try {
                tipoVeiculo = scanner.nextLine().toLowerCase();
                tipoVeiculo = normaliza.normalizar(tipoVeiculo);

                var json = consumoApi.obterDados("https://parallelum.com.br/fipe/api/v1/" + tipoVeiculo
                        + "/marcas");
                //System.out.println(json);

                marcas = converteDadosLista.obterDados(json, Marca.class);
                marcas.stream()
                        .forEach(System.out::println);

            } catch (MismatchedInputException e) {
                System.out.println("Opção digitada incorreta! Tente Carros/Motos/Caminhões");
                tipoVeiculo = "";
            } catch (Exception e) {
                System.out.println("Algo deu errado!");
            }
        }

        //BuscarMarca---------------------------------------------------------------------------------------------------
        String marca = "";
        while (marca.equals("")) {
            System.out.println("Digite a marca desejada:");
            try {
                marca = scanner.nextLine().toLowerCase();
                marca = normaliza.normalizar(marca);

                for (int i = 0; i < marcas.size(); i++) {
                    if (marca.equals(marcas.get(i).nome().toLowerCase())) {
                        marca = marcas.get(i).codigo();
                    }
                }
                var json = consumoApi.obterDados("https://parallelum.com.br/fipe/api/v1/" + tipoVeiculo +
                        "/marcas/" + marca + "/modelos");
                //System.out.println(json);

                modelosResponse = converteDados.obterDados(json, ModelosResponse.class);

                modelosResponse.modelos().stream()
                        .forEach(System.out::println);


            } catch (MismatchedInputException e) {
                System.out.println("Opção digitada incorreta!");
                marca = "";
            } catch (Exception e) {
                System.out.println("Algo deu errado!");
                marca = "";
            }
        }
        //BuscarModelo--------------------------------------------------------------------------------------------------
        String modelo = "";
        while (modelo.equals("")) {
            System.out.println("Digite o código do modelo desejado:");
            try {
                modelo = scanner.nextLine();

                var json = consumoApi.obterDados("https://parallelum.com.br/fipe/api/v1/" + tipoVeiculo +
                        "/marcas/" + marca + "/modelos/" + modelo + "/anos");


                anos = converteDadosLista.obterDados(json, Anos.class);
                anos.stream()
                        .forEach(System.out::println);


            } catch (MismatchedInputException e) {
                System.out.println("Opção digitada incorreta!Tente novamente!");
                modelo = "";
            } catch (Exception e) {
                System.out.println("Algo deu errado!");
                modelo = "";
            }
        }

        //BuscarAno-----------------------------------------------------------------------------------------------------
        String valor = "";

        while (valor.equals("")) {
            System.out.println("Digite o código do ano desejado:");
            try {
                valor = scanner.nextLine();
                var json = consumoApi.obterDados("https://parallelum.com.br/fipe/api/v1/" + tipoVeiculo +
                        "/marcas/" + marca + "/modelos/" + modelo + "/anos/" + valor);

                dadosValor = converteDados.obterDados(json, Valor.class);
                System.out.println(dadosValor);

            } catch (MismatchedInputException e) {
                System.out.println("Opção digitada incorreta!");
                valor = "";
            } catch (Exception e) {
                System.out.println("Algo deu errado!");
                valor = "";
            }
        }
    }
}
