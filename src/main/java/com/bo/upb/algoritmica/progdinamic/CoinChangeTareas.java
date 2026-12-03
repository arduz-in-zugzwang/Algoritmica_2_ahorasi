package com.bo.upb.algoritmica.progdinamic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CoinChangeTareas {

    public static int coinChange(int[] coins, int sum) {
        int[][] memo = new int[coins.length][sum + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        //en las matrices no siempre se inicializa con valor -1,
        // en fibonacci no era necesario por ejemplo
        int total = coinChangeRec(coins, 0, sum, "", memo);
        System.out.println("memo: " + memo[1][5]);
        return total;
    }

    // [1, 2, 3]
    public static int coinChangeRec(int[] coins, int startIndex, int sum, String path, int[][] memo) {
        if (sum == 0) {
//            System.out.println(path);
            return 1;
        }
        if (sum < 0)
            return 0;

        if (memo[startIndex][sum] > -1)
            return memo[startIndex][sum];

        System.out.println("value: "+sum+", coinStart: " + coins[startIndex] + ", path: " + path);
        int total = 0;
        for (int i = startIndex; i < coins.length; i++) {
            total += coinChangeRec(coins, i, sum - coins[i], path+coins[i]+" ", memo);
        }
        memo[startIndex][sum] = total;
        return total;
    }

    public static void tarea(int[] coins, int value){
        String devolver= tareaRec(coins, 0, value).toString();
        System.out.println(devolver);
    }

    public static List<Integer> tareaRec(int[] coins, int startIndex, int value){
        if (value == 0)
            return new ArrayList<>();

        if (value < 0)
            return null;

        List<Integer> mejor = null;
        for (int i = startIndex; i < coins.length; i++) {
            List<Integer> candidato = tareaRec(coins, i, value - coins[i]);
            if (candidato != null){
                candidato.add(coins[i]);
                if (mejor== null || candidato.size() < mejor.size() ){
                    mejor = candidato;
                } else if (candidato.size() == mejor.size()
                        && Collections.max(candidato) > Collections.max(mejor)) {
                    mejor = candidato;
                }
            }
        }
        return mejor;
    }

//    public static int coinChangeRec(int[] coins, int startIndex,int sum, String path, int[][] memo){
//        if (sum == 0) {
//            //System.out.println(path);
//            return 1;
//        }
//        if (sum < 0)
//            return 0;
//
//        if (memo[startIndex][sum] > -1){
//            return memo[startIndex][sum];
//        }
//
//        int total = 0;
//        for (int i = startIndex; i < coins.length; i++) {
//            total += coinChangeRec(coins, i, sum - coins[i], path+coins[i]+" ", memo);
//        }
//
//        memo[startIndex][sum]= total;
//        return total;
//        //lo malo de este es que al aumentar el value como a mas de 1000
//        // tarda mas en ejecutarse, entonces no es eficiente
//    }

    // [1, 2, 3]

//    public static int coinChange(int[] coins, int value) {
//            return coinChangeRec(coins, 0, value, "");
//        }

//    // version 1 (no funciona)
//    public static int coinChangeRec(int[] coins, int value, String path) {
//        if (value == 0) {
//            System.out.println(path);
//            return 1;
//        }
//        if (value < 0)
//            return 0;
//
//        int total = 0;
//        for (int i = 0; i < coins.length; i++) {
//            total += coinChangeRec(coins, value - coins[i], path+coins[i]+" ");
//        }
//        return total;
//    }

    public static void main(String[] args) {
        long time = System.currentTimeMillis();
        int[] coins = {1, 2, 5};
//        System.out.println(coinChange(coins, 4));
        System.out.println("-------------");
//        tarea(coins, 8);
        System.out.println(coinChange(coins, 400));
        System.out.println(System.currentTimeMillis() - time + " milisegundos.");
    }
}
