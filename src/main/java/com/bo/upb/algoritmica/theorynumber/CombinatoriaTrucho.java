package com.bo.upb.algoritmica.theorynumber;

import java.util.Arrays;

public class CombinatoriaTrucho {

    public static int[] combinatoria(int n){
        if (n==0)
            return new int[] {1};
        int[] result = new int[n+1];
        result[0] =1;
        result[result.length -1] =1;
        int num=1;int den=1;
        for (int k = 1 ; k <= n/2; k++) { //valor inferior
            num= num * (n-k+1);
            den *= k;
            result[k] = num/den;
            result[n-k] = result[k];
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(combinatoria(8)));
    }
}
