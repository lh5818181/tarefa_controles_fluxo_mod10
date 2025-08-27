package com.controlefluxo;

import java.util.Scanner;

public class ValidacaoNotas {
    public static void main(String[] args) {

        // Ler as quatro notas do console
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite a primeira nota:");
        double nota1 = leitor.nextDouble();

        System.out.println("Digite a segunda nota:");
        double nota2 = leitor.nextDouble();

        System.out.println("Digite a terceira nota:");
        double nota3 = leitor.nextDouble();

        System.out.println("Digite a quarta nota:");
        double nota4 = leitor.nextDouble();
        
        // Calcular a média
        double media = (nota1 + nota2 + nota3 + nota4) / 4;
        
        System.out.println("\nA média do aluno é: " + media);

        // Lógica de validação com if, else if e else
        if (media >= 7) {
            System.out.println("Status: Aprovado");
        } else if (media >= 5) {
            System.out.println("Status: De recuperação");
        } else {
            System.out.println("Status: Reprovado");
        }
        
        leitor.close();
    }
}