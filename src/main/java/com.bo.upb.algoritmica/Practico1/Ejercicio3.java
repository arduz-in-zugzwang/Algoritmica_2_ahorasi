package com.bo.upb.algoritmica.Practico1;
//Implementar un algoritmo que verifique si un arreglo es simetrico
//  input:  [5, 8, 9, 1, 9, 8, 5]
//  output: true
//input:  [5, 8, 9, 6, 8, 5]
//  output: false
//
//  input:  [5, 8, 9, 1, 9, 8, 7]
//  output: false
public class Ejercicio3 {
    public static boolean Invertir(int[] values) {
        int pi = 0;
        int pf = values.length - 1;

        while (pi<pf) {
            pi++;
            pf--;
            if (values[pi] != values[pf]){
                return false;
            }
        }
        return true;
    }

    static void main(String[] args) {
        int[] values={5, 8, 9, 6, 8, 5};
        System.out.println(Ejercicio3.Invertir(values));
    }
}
