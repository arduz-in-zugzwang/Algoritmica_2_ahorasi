package com.bo.upb.algoritmica.progdinamic;

import java.util.Arrays;

/**
 * CoinChange
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class CoinChangeMemo {

    public static int coinChange(int[] coins, int sum) {
        int[][] memo = new int[coins.length][sum + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        int total = coinChangeRec(coins, 0, sum, "", memo);
//        System.out.println("memo: " + memo[1][5]);
        System.out.println((Arrays.deepToString(memo)));
        return total;
    }

    // [1, 2, 3]
    public static int coinChangeRec(int[] coins, int startIndex, int sum, String path, int[][] memo) {
        if (sum == 0) {
            System.out.println(path);
            return 1;
        }
        if (sum < 0)
            return 0;

        if (memo[startIndex][sum] > -1)
            return memo[startIndex][sum];

        //System.out.println("value: "+sum+", coinStart: " + coins[startIndex] + ", path: " + path);
        int total = 0;
        for (int i = startIndex; i < coins.length; i++) {
            total += coinChangeRec(coins, i, sum - coins[i], path+coins[i]+" ", memo);
        }
        memo[startIndex][sum] = total;
        return total;
    }

    public static void main(String[] args) {
//        int[] coins = {1, 2, 3};
//        //System.out.println(coinChangeRec(coins, 0, 4, ""));
//        System.out.println(coinChange(coins, 4));

        int[] coins = {1, 2, 5};
        long time = System.currentTimeMillis();
        System.out.println(coinChange(coins, 10)); // prueba con 1000 en adelante
        System.out.println("time: " + (System.currentTimeMillis() - time));
        // para 10 -> 23 prints

        // con 1000, result: 50401, tarda como 2 seg
        // con 1500, result: 113101, tarda como 7 seg
        // con 2000, result: 200801, tarda como 21 seg
        // con 3000, result: , tarda como 104 seg
        // con 4000 da stackoverflow
    }
}
