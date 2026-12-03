package com.bo.upb.algoritmica.progdinamic;

import java.util.*;

public class LCS {
    ///avance en clase solo necesitaba una funcion
//    public static int lcs(String s1, String s2) {
//        if (s1.isEmpty() || s2.isEmpty())
//            return 0;
//
//        int[][] dp = new int[s1.length() + 1][s2.length() + 1];
//        for (int f = 1; f < dp.length; f++) {
//            for (int c = 1; c < dp[0].length; c++) {
//                if (s1.charAt(f - 1) == s2.charAt(c - 1)) { // match
//                    dp[f][c] = dp[f - 1][c - 1] + 1;
//                } else { // no match
//                    dp[f][c] = Math.max(dp[f - 1][c], dp[f][c - 1]);
//                }
//            }
//        }
//        printMatriz(dp);
//        //return dp[s1.length()][s2.length()];
//        return dp[dp.length - 1][dp[0].length - 1];
//    }

    /// la participacion amiga date cuenta pero ahora con mascara solo q ahora la vaina devuelve matriz
    public static int[][] lcs(String s1, String s2){
        return lcsMatriz(s1,s2,new int[s1.length() + 1][s2.length() + 1]);
    }

    public static int[][] lcsMatriz(String s1, String s2, int[][] nuevo){
        if (s1.isEmpty() || s2.isEmpty() ) return nuevo;

        int[][] dp= nuevo;
        //primero fila
        for (int f = 1; f <dp.length; f++) {
            for (int c = 1; c < dp[0].length ; c++) {
                if(s1.charAt(f-1) == s2.charAt(c-1)){ //match
                    dp[f][c]=dp[f-1][c-1]+1;
                }else {
                    dp[f][c]=Math.max(dp[f-1][c], dp[f][c-1]);
                }
            }
        }
//        printMatriz(dp);
        return dp; //DEVOLVER LA MATRIZ
    }

    /// aqui la funcion Dios quiera que de :c
    //mascara
    public static List<String> subcademaMasLarga(String s1, String s2){
        int[][] nuevo= lcs(s1,s2); //devuelve la matriz ya generada
        return subcadenaMasLargaRec(s1,s2,s1.length(), s2.length(),nuevo);
    }

    public static List<String> subcadenaMasLargaRec(String s1, String s2, int fila, int columna, int[][] dp) {

        if (fila == 0 || columna == 0) {
            List<String> base = new ArrayList<>();
            base.add("");
            return base;
        }

        if (s1.charAt(fila - 1) == s2.charAt(columna - 1)) { //match
            List<String> previas = subcadenaMasLargaRec(s1, s2, fila-1, columna-1, dp);
            List<String> resultado = new ArrayList<>();
            for (String p : previas) {
                resultado.add(p + s1.charAt(fila - 1));
            }
            return resultado;
        }

        int arriba = dp[fila - 1][columna];
        int izquierda = dp[fila][columna - 1];

        if (arriba > izquierda) {
            return subcadenaMasLargaRec(s1,s2,fila-1,columna,dp); //ir arriba
        }
        if (izquierda > arriba) {
            return subcadenaMasLargaRec(s1,s2,fila,columna-1,dp); //ir izquierda
        }

        List<String> porArriba = subcadenaMasLargaRec(s1,s2,fila-1,columna,dp);
        List<String> porIzquierda = subcadenaMasLargaRec(s1,s2,fila,columna-1,dp);

        for (String s : porIzquierda) {
            if (!porArriba.contains(s)) {
                porArriba.add(s);
            }
        }
        return porArriba;
    }

    public static int[][] cambiarValores(int n, int m, String[][] parcela){ //digamos que ya nos pasan la matriz ya creada
        int[][] nuevo= new int[parcela.length][parcela[0].length];
        for (int i = 0; i < parcela.length; i++) {
            for (int j = 0; j < parcela[0].length; j++) {
                if (parcela[i][j].equals(".")){
                    nuevo[i][j]=1;
                }else {
                    nuevo[i][j]=0;
                }
            }
        }
        return nuevo;
    }

    public static int goku(int n, int m, String[][] parcela){
        if (n <0 && m >1001) return 0;
        int[][] ahorasi= cambiarValores(n,m,parcela);
        return milk(n,m,0,0,ahorasi);
    }

    public static int milk(int n, int m, int x, int y, int[][] parcela) {
        if (x >= n || y >= m) return 0;
        if (parcela[x][y] == 0) return 0;
        if (x == n - 1 && y == m - 1) return 1;

        int total = 0;

        if (y + 1 < m) {
            total += milk(n, m, x, y + 1, parcela);
        }
        if (x + 1 < n) {
            total += milk(n, m, x + 1, y, parcela);
        }

        return total;
    } //ahora hay que hacer lo mismo pero con tablas

    public static void printMatriz(int[][] m){
        for (int[] row : m) {
            System.out.println(Arrays.toString(row));
        }
    }

    private static void swap(int[] values, int i, int j) {
        int aux = values[i];
        values[i] = values[j];
        values[j] = aux;
    }

//    public static int subarregloMax(int[] numeros) {
//        int[] aux = new int[numeros.length];
//
//        aux[0] = numeros[0];
//
//        for (int i = 1; i < numeros.length; i++) {
//            aux[i] = Math.max(numeros[i], aux[i - 1] + numeros[i]);
//        }
//
//        int maximo = aux[0];
//
//        for (int i = 1; i < numeros.length; i++) {
//            if (aux[i] > maximo) {
//                maximo = aux[i];
//            }
//        }
//
//        return maximo;
//    }

    public static List<Integer> subarregloMax(int[] numeros) {
//        int[] aux = new int[numeros.length];
//
//        aux[0] = numeros[0];
//
//        for (int i = 1; i < numeros.length; i++) {
//            aux[i] = Math.max(numeros[i], aux[i - 1] + numeros[i]);
//        }
//
//        int maximo = aux[0];
//
//        for (int i = 1; i < numeros.length; i++) {
//            if (aux[i] > maximo) {
//                maximo = aux[i];
//            }
//        }
//
//        return maximo;
        return null;
    }

    public static void main(String[] args) {
        String s1= "ABCBDAB";
        String s2= "BDCABA";
        String[][] parcela= {
                {".", ".","F"},
                {".", ".","."},
                {".", "F","."}
        };

//        System.out.println(lcs(s1,s2));
        System.out.println(subcademaMasLarga("ABCBDAB", "BDCABA"));
        System.out.println("-----------------------");
        System.out.println(subarregloMax(new int[]{-4, 5, 7, -6, 10, -15, 3}));      // esperado: 16
        System.out.println(subarregloMax(new int[]{-3, 1, -2, 6, -4, 2}));           // esperado: 6
        System.out.println(subarregloMax(new int[]{5, 7, 6, 10, 3}));                // esperado: 31 (todos positivos)
        System.out.println(subarregloMax(new int[]{-8, -3, -6, -2, -5}));            // esperado: -2 (todos negativos)
        System.out.println(subarregloMax(new int[]{7}));                             // esperado: 7 (un solo elemento)
        System.out.println(subarregloMax(new int[]{2, -1, 2, 3, -9, 4}));            // esperado: 6
        System.out.println(subarregloMax(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        System.out.println("-----------------------");
        System.out.println(goku(3,3,parcela));
    }
}
