package com.bo.upb.algoritmica.sort;

import java.util.Arrays;

/**
 * BubbleSort
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class BubbleSort {
    // funcion que permite intercambiar elementos de un array
    private static void swap(int[] values, int i, int j) {
        int aux = values[i];
        values[i] = values[j];
        values[j] = aux;
    }

    public static void sort(int[] values) {
        for (int limite = values.length - 2; limite >= 0  ; limite--) {
            for (int i = 0; i <= limite; i++) {
                //System.out.println("aaa");
                if (values[i] > values[i + 1])
                    swap(values, i, i + 1);
            }
        }
    }

    public static void sortM1(int[] values) {
        boolean flag = true;
        int limite = values.length - 2;
        while (limite >= 0 && flag == true) {
//        for (int limite = values.length - 2; limite >= 0  ; limite--) {
            flag = false;
            for (int i = 0; i <= limite; i++) {
                System.out.println("aaa M2");
                if (values[i] > values[i + 1]) {
                    swap(values, i, i + 1);
                    flag = true;
                }
            }
            limite--;
        }
    }

    public static void sortM2(int[] values) {
        int pfi;
        int limite = values.length - 2;
        while (limite >= 0) {
            pfi = limite;
            for (int i = 0; i <= limite; i++) {
                //System.out.println("aaa M1 limite: " + limite + " i: " + i);
                if (values[i] > values[i + 1]) {
                    swap(values, i, i + 1);
                    pfi = i;
                }
            }
            limite = pfi - 1;
        }
    }

    public static void main(String[] args) {
        //int[] values = {4, 3, 8, 1, 5, 7, 2, 9, 6};
//        int[] values = {1, 2, 3, 4, 5, 7 ,9 ,8, 6};
        int[] values = {9, 8, 7, 1, 4, 3, 2, 5, 6};
        BubbleSort.sort(values);
        //BubbleSort.sortM2(values);
        System.out.println(Arrays.toString(values));
    }
}
