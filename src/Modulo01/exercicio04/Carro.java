package Modulo01.exercicio04;

import java.time.Year;

public class Carro {
    String modelo;
    int ano;
    String cor;

    void exibirFichaTecnica() {
        System.out.println("\n----- Ficha Técnica do Carro -----");
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Cor: " + cor);
    }

    void idadeDoCarro() {
        int anoAtual = Year.now().getValue();
        System.out.println("Idade: " + (anoAtual - ano));
    }
}