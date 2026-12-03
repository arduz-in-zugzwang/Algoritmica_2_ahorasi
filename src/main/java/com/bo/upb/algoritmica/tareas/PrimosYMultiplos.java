package com.bo.upb.algoritmica.tareas;

import com.bo.upb.algoritmica.theorynumber.Primo;

import java.util.List;
import java.util.Objects;

public class PrimosYMultiplos {
    public static List<Integer> encontrarE(int n){
        //1 < e < n
        List<Integer> primos= Primo.cribaEratostenes(n);
        primos.removeLast();
        List<Integer> multiplos= Primo.divisores(n);
        multiplos.removeFirst();
        multiplos.removeLast();

        for (int i = 0; i < primos.size(); i++) {
            for (int j = 0; j < multiplos.size(); j++) {
                if (Objects.equals(primos.get(i), multiplos.get(j) )) {
                    primos.remove(i);
                }
            }

        }
//        System.out.println(primos);
//        System.out.println(multiplos);
        return primos;
    }

    public static int encontrar(int n){
        return encontrarE(n).getFirst();
    }

    public static void main(String[] args) {
        System.out.println(encontrarE(3));;
    }
}
