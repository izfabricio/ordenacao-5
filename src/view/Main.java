package view;

import controller.Ordec;

public class Main {
    public static void main(String[] args) {
        Ordec ordenacao = new Ordec();

        int[] vetor1 = {74, 20, 74, 87, 81, 16, 25, 99, 44, 58};
        int[] vetor2 = {44, 43, 42, 41, 40, 39, 38};
        int[] vetor3 = {101, 102, 103, 125, 124, 123, 104, 105, 106, 122};

        System.out.println("=== BUBBLE SORT ===");

        int[] resultado1 = ordenacao.bubble(vetor1.clone());
        System.out.print("Vetor 1: ");
        for (int i = 0; i < resultado1.length; i++) {
            System.out.print(resultado1[i] + " ");
        }
        System.out.println();

        int[] resultado2 = ordenacao.bubble(vetor2.clone());
        System.out.print("Vetor 2: ");
        for (int i = 0; i < resultado2.length; i++) {
            System.out.print(resultado2[i] + " ");
        }
        System.out.println();

        int[] resultado3 = ordenacao.bubble(vetor3.clone());
        System.out.print("Vetor 3: ");
        for (int i = 0; i < resultado3.length; i++) {
            System.out.print(resultado3[i] + " ");
        }
        System.out.println();
        System.out.println("\n=== MERGE SORT ===");

        int[] resultado4 = ordenacao.merge(vetor1.clone());
        System.out.print("Vetor 1: ");
        for (int i = 0; i < resultado4.length; i++) {
            System.out.print(resultado4[i] + " ");
        }
        System.out.println();

        int[] resultado5 = ordenacao.merge(vetor2.clone());
        System.out.print("Vetor 2: ");
        for (int i = 0; i < resultado5.length; i++) {
            System.out.print(resultado5[i] + " ");
        }
        System.out.println();

        int[] resultado6 = ordenacao.merge(vetor3.clone());
        System.out.print("Vetor 3: ");
        for (int i = 0; i < resultado6.length; i++) {
            System.out.print(resultado6[i] + " ");
        }
        System.out.println();
    }
}