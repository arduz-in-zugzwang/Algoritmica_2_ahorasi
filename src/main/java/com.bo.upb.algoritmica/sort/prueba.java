package com.bo.upb.algoritmica.sort;

import java.util.Scanner;

//  Implementar un algoritmo que reciba como entrada una cadena y devuelva true si cada uno de los
//  paréntesis de apertura tiene su paréntesis cerrado,
//   caso contrario retornar false.
//        boolean brackets(String cadena);
//   Ejemplos:
//      "(())()"           retornar true
//      "Tengase (que) puede haber otros simbolos."   retornar true
//      "+(-():"           retornar false
//      ":)"               retornar false
public class prueba {
    public static boolean search(int[] values, int valuetosearch){
        int pi=0;
        int pf=values.length-1;
        while (valuetosearch< values.length){
            int half=(pi+pf)/2;
            if (values[half]<valuetosearch){
                pi= half+1;
            } else if (values[half]==valuetosearch) {
                return true;
            } else if (values[half]>valuetosearch) {
                pi= half -1;
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[] values={1,2,3,4,5};
        System.out.println(prueba.search(values,2));
    }
}
