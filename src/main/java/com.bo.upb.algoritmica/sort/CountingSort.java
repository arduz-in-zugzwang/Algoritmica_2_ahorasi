package com.bo.upb.algoritmica.sort;

import java.util.Arrays;

public class CountingSort {

    public static void sort(int[] values){
        Integer max= Integer.MIN_VALUE;
        int i=0;
        while (i < values.length){
            if (values[i] > max){
                max = values[i];
//                System.out.println(max);
            }
            i++;
        }
        int[] aux= new int[max+1];
        for (int value : values) {
                aux[value]++;
            //System.out.println(Arrays.toString(aux));
        }

        int[] ordenado= new int[values.length];
        int contador=0;
        for (int j = 0; j <= max; j++) {
            while(aux[j] != 0){
                ordenado[contador] = j;
                contador++;
                aux[j]--;
            }
        }
        System.out.println(Arrays.toString(ordenado));

    }

    public static void main(String[] args) {
        int[] values = {4, 2, 2, 8, 3, 3, 1};
        System.out.println(Arrays.toString(values));
        CountingSort.sort(values);
    }
// Ejemplo de uso:
// int[] arr = {4, 2, 2, 8, 3, 3, 1};
// countingSort(arr)  →  [1, 2, 2, 3, 3, 4, 8]
}
