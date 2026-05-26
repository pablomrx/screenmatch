package Modulo04.exercicio01;

public class ConversorMoeda implements ConversaoFinanceira {
    @Override
    public void converterDolarParaReal(double valorDolar) {
        double cotacaoDolar = 5.05;
        double valorReal = valorDolar * cotacaoDolar;
        System.out.printf("O valor em reais é: R$%.2f%n", valorReal);
    }
}