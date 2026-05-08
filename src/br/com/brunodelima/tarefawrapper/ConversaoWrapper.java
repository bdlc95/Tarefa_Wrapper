package br.com.brunodelima.tarefawrapper;

import java.util.Scanner;

public class ConversaoWrapper {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Leitura do valor numérico do console
        System.out.print("Digite um valor numérico inteiro: ");
        int valorPrimitivo = scanner.nextInt();

        // Conversão do tipo primitivo (int) para o tipo Wrapper (Integer)
        Integer valorWrapper = Integer.valueOf(valorPrimitivo);

        // Impressão dos resultados no console
        System.out.println("\n--- Resultado da Conversão ---");
        System.out.println("Tipo primitivo (int)   : " + valorPrimitivo);
        System.out.println("Tipo Wrapper (Integer) : " + valorWrapper);
        System.out.println("Classe do Wrapper      : " + valorWrapper.getClass().getName());

        scanner.close();
    }
}