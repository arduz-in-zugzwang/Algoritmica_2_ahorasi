package com.bo.upb.algoritmica.progdinamic;

/**
 * CoinChange
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class CoinChange {

    public static int coinChange(int[] coins, int value) {
        return coinChangeRec(coins, 0, value, "");
    }

    // [1, 2, 3]
    public static int coinChangeRec(int[] coins, int startIndex, int value, String path) {
        if (value == 0) {
            System.out.println(path);
            return 1;
        }
        if (value < 0)
            return 0;

        int total = 0;
        for (int i = startIndex; i < coins.length; i++) {
            total += coinChangeRec(coins, i, value - coins[i], path+coins[i]+" ");
        }
        return total;
    }

    // version 1 (no funciona)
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
        int[] coins = {1, 2, 3};
        //System.out.println(coinChangeRec(coins, 0, 4, ""));
        System.out.println(coinChange(coins, 4));
    }
}
