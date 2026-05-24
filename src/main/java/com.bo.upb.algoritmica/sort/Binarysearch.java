package com.bo.upb.algoritmica.sort;

import java.util.Arrays;
import java.util.Scanner;

public class Binarysearch {

    public static boolean search(int[] values, int valueToSearch) {
        int pi=0;
        int pf= values.length -1;
        int half;
        int n=4;
        while (pi <= pf){ //obtener la posicion del medio
            half= (pi+pf)/2 ;
            if (values[half] == valueToSearch){
                return true;
            }else if (values[half] <valueToSearch ){ //partederecha
                pi= half+1;
            } else {
                pf= half-1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        // [1,2,3,4,5], values.length -1=3;
// Indice: 0,1,2,3,4
 //       Scanner sc= new Scanner(System.in);
//        System.out.println("Insertar numero a buscar: ");
//        int n= sc.nextInt();
        int[] values={1,2,3,4,5};
        System.out.println(Binarysearch.search(values, 2));
    }
}
