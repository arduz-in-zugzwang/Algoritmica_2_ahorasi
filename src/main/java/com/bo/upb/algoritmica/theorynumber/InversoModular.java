package com.bo.upb.algoritmica.theorynumber;

public class InversoModular {
//    public static Integer inversoModular(int a, int m){
//        int[] arrayBezout = Primo.mcdEuclidesExt(a,m);
//        //otra forma: llamar otra vez mcd entero
//        //lo malo: no es óptimo xd
//        if (arrayBezout[0] != 1) return null;
//        int x= arrayBezout[1];
//        if (m>a)
//            x= arrayBezout[2];
//        if (x<0)
//            x= (x+m) % m;
//        return x;
//    }
    public static Integer inversoModular(int a, int m) {
        int[] arrayBezout = Primo.mcdEuclidesExt(a, m);

        if (arrayBezout[0] != 1) return null;

        int x = arrayBezout[1];

        return (x % m + m) % m;
    }

    public static void main(String[] args) {
        System.out.println(inversoModular(7,5));
        System.out.println(inversoModular(5,7));
        System.out.println(inversoModular(10,3));
//        System.out.println(inversoModular(2,6));
//        System.out.println(inversoModular(3,7));

    }
}
