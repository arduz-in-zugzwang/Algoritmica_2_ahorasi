package com.bo.upb.algoritmica.progdinamic;


import com.bo.upb.algoritmica.progdinamic.mcm.Matriz;

import java.util.Arrays;
import java.util.List;

public class MCM {
    //la cantidad mínima de operaciones que se hace al multiplicar matrices (ver clase Matriz)
    public static int minOperaciones(List<Matriz> matrices, int pi, int pf){
        if (pi==pf) //si los rangos son iguales -> rango de un solo elemento (una matriz)
            return 0;
        if (pi+1 == pf) //si tengo que multiplicar 2 matrices -> rango de 2 matrices
            //                p               *             q                  *                r
            return matrices.get(pi).getRows() *  matrices.get(pi).getColumns() * matrices.get(pf).getColumns();
                //        cantidad filas      |      cantidad columnas

        int minOperaciones= Integer.MAX_VALUE;

        for (int k = pi; k <pf ; k++) {
            int left=minOperaciones(matrices, pi, k);
            int right=minOperaciones(matrices, k+1, pf);
            // producto del rango izquierdo con el del derecho
            int both= matrices.get(pi).getRows() * matrices.get(k).getColumns() * matrices.get(pf).getColumns();
            int cantidadOperaciones = left + right + both;
            System.out.println(String.format("[%s-%s] (%s),  [%s-%s] (%s), both: %s, cantidad_operaciones:%s"
                    ,pi,k,left,k+1,pf,right,both,cantidadOperaciones));
            minOperaciones = Math.min(minOperaciones, cantidadOperaciones);
        }
        return minOperaciones;
    }

    public static String obtenerOrden(List<Matriz> matrices, int pi, int pf) {
        if (pi == pf)
            return matrices.get(pi).getName();

        if (pi + 1 == pf)
            return "(" + matrices.get(pi).getName()
                    + matrices.get(pf).getName() + ")";

        int minOperaciones = Integer.MAX_VALUE;
        int mejorK = -1;

        for (int k = pi; k < pf; k++) {
            int left = minOperaciones(matrices, pi, k);
            int right = minOperaciones(matrices, k + 1, pf);

            int both = matrices.get(pi).getRows()
                    * matrices.get(k).getColumns()
                    * matrices.get(pf).getColumns();

            int cantidadOperaciones = left + right + both;

            if (cantidadOperaciones < minOperaciones) {
                minOperaciones = cantidadOperaciones;
                mejorK = k;
            }
        }

        String izquierda = obtenerOrden(matrices, pi, mejorK);
        String derecha = obtenerOrden(matrices, mejorK + 1, pf);

        return "(" + izquierda + derecha + ")";
    }


    public static String parentesisMasc(String caracteres) {

        char[][] multiplicaciones = {
                {'b', 'b', 'a'},
                {'c', 'b', 'a'},
                {'a', 'c', 'c'}
        };

        int n = caracteres.length();

        boolean[][] calculado = new boolean[n][n];
        String[][] dp = new String[n][n];

        String resultado = parentesis(
                caracteres, 0, n - 1,
                multiplicaciones, dp, calculado
        );

        return resultado.contains("a") ? "SI" : "NO";
    }

    public static String parentesis(String caracteres, int pi, int pf, char[][] multiplicaciones,
                                    String[][] dp, boolean[][] calculado) {

        if (calculado[pi][pf]) {
            return dp[pi][pf];
        }

        if (pi == pf) {
            dp[pi][pf] = Character.toString(caracteres.charAt(pi));

        } else {

            String operaciones = "";

            for (int k = pi; k < pf; k++) {
                String left = parentesis(caracteres, pi, k, multiplicaciones, dp, calculado);
                String right = parentesis(caracteres, k + 1, pf, multiplicaciones, dp, calculado);
                operaciones += combinar(left, right, multiplicaciones);
            }

            dp[pi][pf] = operaciones;
        }

        calculado[pi][pf] = true;

        return dp[pi][pf];
    }

    public static String combinar(
            String left, String right, char[][] multiplicaciones) {

        String resultado = "";

        for (int i = 0; i < left.length(); i++) {
            for (int j = 0; j < right.length(); j++) {

                char a = left.charAt(i);
                char b = right.charAt(j);

                int fila = a - 'a';
                int columna = b - 'a';

                char letra = multiplicaciones[fila][columna];

                if (!resultado.contains(Character.toString(letra))) {
                    resultado += letra;
                }
            }
        }

        return resultado;
    }


    public static void main(String[] args) {
        List<Matriz> matrices;
        int minOp;

        // 2, 3, 4, 2
//        matrices = Arrays.asList(
//                new Matriz("A", 2, 3)
//                , new Matriz("B", 3, 4)
//                , new Matriz("C", 4, 2)
//        ); // minOperaciones: 36 A(BC)
//
//
//        // 10, 30, 5, 60, 8
//        matrices = Arrays.asList(
//                new Matriz("A", 10, 30)
//                , new Matriz("B", 30, 5)
//                , new Matriz("C", 5, 60)
//                , new Matriz("D", 60, 8)
//        ); // minOperaciones: 4300 (AB)(CD)
//
//        // 2, 3, 3, 4, 2, 5, 4, 3
        matrices = Arrays.asList(
                new Matriz("A", 2, 3)
                , new Matriz("B", 3, 3)
                , new Matriz("C", 3, 4)
                , new Matriz("D", 4, 2)
                , new Matriz("E", 2, 5)
                , new Matriz("F", 5, 4)
                , new Matriz("G", 4, 3)
        ); // minOperaciones: 130 (A(B(CD)))((EF)G)

        //devolver un arreglo ? no se jaj
        //modificar algoritmo donde se devuelve la cantidad minima de operaciones
        // cuando tenga una matriz la devuelvo esa no ma: A
        // cuando hay 2 matrices devuelvo ambos nombres con parentesis: (BC)

        //aplicar memorizarcion deberia ser con tabla sin recursividad (miedo)
        //desde un valor a otro

        System.out.println(minOperaciones(matrices,0, matrices.size()-1));
        System.out.println(obtenerOrden(matrices,0, matrices.size()-1));
        System.out.println("-------------------");
        System.out.println(parentesisMasc("bbbba"));
        System.out.println(parentesisMasc("bacb"));
    }
}
