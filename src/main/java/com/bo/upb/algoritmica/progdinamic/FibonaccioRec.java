package com.bo.upb.algoritmica.progdinamic;

import java.util.Arrays;

public class FibonaccioRec {

    public static int fibonacciRec(int n, int[] memo){
        if (n==1 || n==2) return 1;
        if (memo[n] != 0){
            return memo[n];
        }

        memo[n]= fibonacciRec(n-1, memo) + fibonacciRec(n-2, memo);
        System.out.println(Arrays.toString(memo));
        return memo[n];
    }

    public static void main(String[] args) {
        int n=5;
        System.out.println(fibonacciRec(n, new int[n+1]));
    }
}
