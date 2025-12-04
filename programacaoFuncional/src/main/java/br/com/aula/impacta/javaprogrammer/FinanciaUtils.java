package br.com.aula.impacta.javaprogrammer;

public class FinanciaUtils {
    public static double calcularJuros(double valorInicial, double taxaJuros){
        double razao = taxaJuros / 100;
        double juros = valorInicial * razao;
        return valorInicial + juros;

    }
}
