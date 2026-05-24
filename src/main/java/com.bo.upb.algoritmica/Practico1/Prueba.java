package com.bo.upb.algoritmica.Practico1;

public class Prueba {
    public int pro2(int n){

        int a = 0 ;
        int c = 0;

        while ( a <= n + 1 ) {
            int b = 0;
            while (b < a) {
                System.out.println("prueba");
                b++;
                c++;
            }
            a ++;
        }
        return c;
    }

    public static void main() {
        int n=2;
        Prueba p = new Prueba();          // crear objeto
        int resultado = p.pro2(n);        // llamar método

        System.out.println("Total: " + resultado);
    }

}

