package com.bo.upb.algoritmica.Practico1;

import java.util.ArrayList;

public class Intento {
    public static void main() {
        ArrayList<Integer> l= new ArrayList<>(7);
        l.add(1);
        l.add(2);
        l.add(3);
        l.add(4);
        l.add(5);
        l.add(92);
        l.add(122);
        l.add(1456);
        int buscar = 92;
        boolean encontrado = false;

        for (int val : l) {
            if (val == buscar) {
                encontrado = true;
                break; // ya lo encontró, no necesita seguir
            }
        }

        if (encontrado) {
            System.out.println("El " + buscar + " SÍ está en la lista");
        } else {
            System.out.println("El " + buscar + " NO está en la lista");
        }
    }
}
