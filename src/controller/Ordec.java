package controller;

import br.edu.fateczl.bubblesort.Ordenacao;

public class Ordec {

    public Ordec() {
        super();
    }

    public int[] bubble(int[] vetor) {
        Ordenacao.bubbleSort(vetor);
        return vetor;
    }

    public int[] merge(int[] vetor) {
        Ordenacao.mergeSort(vetor);
        return vetor;
    }
}