package Listas.Exemplos;

import java.util.*;
import java.util.stream.Collectors;

record Produto(String nome, String categoria, double preco) {
}

public class LojaAnalytics {
    public static void main(String args[]) {
        List<Produto> produtos = List.of(
                new Produto("Mouse", "Periféricos", 120.0),
                new Produto("Teclado", "Periféricos", 250.0),
                new Produto("Monitor", "Monitores", 900.0),
                new Produto("Cabo HDMI", "Cabos", 40.0));

        List<String> caros = produtos.stream()
                .filter(p -> p.preco() > 100.0)
                .map(p -> p.nome().toUpperCase())
                .collect(Collectors.toList());

        double totalPerifericos = produtos.stream()
                .filter(p -> p.categoria().equals("Periféricos"))
                .map(Produto::preco)
                .reduce(0.0, Double::sum);

        Map<String, List<Produto>> porCategoria = produtos.stream()
                .collect(Collectors.groupingBy(Produto::categoria));

        Map<String, Double> somaPorCategoria = produtos.stream()
                .collect(Collectors.groupingBy(
                        Produto::categoria,
                        Collectors.summingDouble(Produto::preco)));
    }
}
