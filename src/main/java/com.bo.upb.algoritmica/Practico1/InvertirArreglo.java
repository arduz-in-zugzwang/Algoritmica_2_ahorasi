package com.bo.upb.algoritmica.Practico1;

import java.util.Arrays;

public class InvertirArreglo {
    private static void swap(int[] values, int i, int j) {
        int aux = values[i];
        values[i] = values[j];
        values[j] = aux;
    }

    public static void Invertir(int[] values) {
        int pi = 0;
        int pf = values.length - 1;

        while (pi < pf) {
            swap(values, pi, pf);
            pi++;
            pf--;
        }
    }

    static void main() {
        int[] values={4, 2, 8, 1, 5};
        System.out.println("Arreglo original: "+Arrays.toString(values));
        InvertirArreglo.Invertir(values);
        System.out.println("Arreglo invertido: "+Arrays.toString(values));
    }
}
