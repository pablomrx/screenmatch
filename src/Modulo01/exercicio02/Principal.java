package Modulo01.exercicio02;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        Calculadora calculadora = new Calculadora();
        System.out.println("Insira um valor para ser dobrado: ");
        int numero = leitura.nextInt();
        calculadora.dobraValor(numero);
    }
}
