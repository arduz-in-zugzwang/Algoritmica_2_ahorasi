package com.bo.upb.algoritmica.sort;

import java.util.Arrays;

public class QuickSort {
    private static void swap(int[] values, int i, int j) {
        int aux = values[i];
        values[i] = values[j];
        values[j] = aux;
    }
    public static void sort(int[] values, int pi, int pf) {
        if (pi == pf)
            return;

        boolean isPivoteLeft = true; //bandera
        int l = pi, r = pf;
        while (l != r) {
            if (isPivoteLeft) {
                if (values[l] > values[r]) {
                    swap(values, l, r);
                    isPivoteLeft = false;
                    l++;
                } else {
                    r--;
                }
            } else { // pivote right
                if (values[r] < values[l]) {
                    swap(values, l, r);
                    isPivoteLeft = true;
                    r--;
                } else {
                    l++;
                }
            }
        }
        //System.out.println("l: " + l);
        if (l > pi && l < pf) {
            sort(values, pi, l - 1);
            sort(values, l + 1, pf);
        } else if (l == pi) { // solo hay parte derecha
            sort(values, l + 1, pf);
        } else { // solo parte izq
            sort(values, pi, l - 1);
        }
    }

    public static void main(String[] args) {
        //int[] values = {4, 3, 8, 1, 5, 7, 2, 9, 6};
        int[] values = {4, 3, 0, 1, 5, 6, 2, 7, 9, 8};
        QuickSort.sort(values, 0, values.length - 1);
        System.out.println(Arrays.toString(values));
    }
}
