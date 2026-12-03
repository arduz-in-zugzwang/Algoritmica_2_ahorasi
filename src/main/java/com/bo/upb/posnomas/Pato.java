package com.bo.upb.posnomas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Pato {
    public static String palindromo(String palabra ){
        char[] letras = palabra.toCharArray();
        int n = letras.length;
        int[][] memoria = new int[n][n];

        for (int[] row : memoria) {
            Arrays.fill(row,-1);
        }
        int longitud = resolver(letras, 0, n - 1, memoria);
//        printMatriz(memoria);
//        System.out.println(longitud);
        return reconstruir(letras, 0, n - 1, memoria);
    }

    public static int resolver(char[] letras, int i, int j, int[][] memoria){
        if (i>j) return 0;
        if (i==j){
            memoria[i][j]=1;
            return 1;
        }
        if (memoria[i][j] != -1) return memoria[i][j];
        int max;

        if (letras[i] == letras[j]) {
            max =2 + resolver(letras, i+1, j-1, memoria);
        } else {
            int izq= resolver(letras, i+1, j, memoria);
            int der= resolver(letras, i, j-1, memoria);
            if (izq== der){
                max= izq;
            }else {
                max = Math.max(izq, der);
            }
        }

        memoria[i][j] = max;

        return max;
    }

    public static String reconstruir(char[] letras, int i, int j, int[][] memoria) {
        if (i > j) return "";

        if (i == j) {
            return String.valueOf(letras[i]);
        }

        if (letras[i] == letras[j]) {
            return letras[i]
                    + reconstruir(letras, i + 1, j - 1, memoria)
                    + letras[j];
        } else {
            if (memoria[i + 1][j] >= memoria[i][j - 1]) {
                return reconstruir(letras, i + 1, j, memoria);
            } else {
                return reconstruir(letras, i, j - 1, memoria);
            }
        }
    }

    public static void printMatriz(int[][] m){
        for (int[] row : m) {
            System.out.println(Arrays.toString(row));
        }
    }

    public static void main(String[] args) {
        String[] palabra= {"RECONOCER","MERODEADOR","ARADAROSOSOMI", "OSORASODAR"};
        for (String s : palabra) {
            System.out.println(palindromo(s));
        }
    }
}
