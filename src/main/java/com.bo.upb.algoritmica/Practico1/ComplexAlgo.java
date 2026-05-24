package com.bo.upb.algoritmica.Practico1;

public class ComplexAlgo {
    int test (int n) {
        int a = 0;
        int c = 0;
        while (a < n + 1) {
            int b = a;
            while (b <= 2 * n) {
                b++;
                c++;
            }
            a++;
        }
        return c * n;
    }
}
