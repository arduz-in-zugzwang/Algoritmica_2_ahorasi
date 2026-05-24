package com.bo.upb.algoritmica.Practico1;

public class Ejercicio1 {
    public static boolean VerArreglo(int[] values) {
        int i;
        for (i = 0; i < values.length-1; i++) {
            if (values[i] > values[i + 1]) {
                return false;
            }
        }
        return true;
    }

    static void main() {
        int[] values={1,2,6,4,5};
        System.out.println(Ejercicio1.VerArreglo(values));
    }
}
