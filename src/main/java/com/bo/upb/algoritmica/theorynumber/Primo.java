package com.bo.upb.algoritmica.theorynumber;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Primo {

    public static boolean esPrimo(int n){
        if (n<2) return false;
        if (n==2) return true; //2 es el unico primo
        if (n%2==0) return false; //no se preguntan por lo pares
        // porque si n es par entonces no es primo

        int limit =(int) Math.sqrt(n);
        for (int i = 3; i <= limit ; i++) {
            if (n % i ==0){
                return false;
            }
        }
        return true;
    }

    public static List<Integer> cribaEratostenes(int n) {
        boolean[] criba = new boolean[n+1]; //para no usar n-1 despues xd
        Arrays.fill(criba, true); //para que los valores de la lista sea true por defecto
        int limit =(int) Math.sqrt(n);
        for (int i = 2; i <= limit ; i++) {
            if (criba[i]) {
                for (int j = i*2; j < n; j=j+i) {
                    criba[j]= false;
                }
            }
        }
        List<Integer> primos= new LinkedList<>(); //uso para recorrer
        // todo de un saque o solo para añadir al final
        for (int i = 2; i <= n ; i++) {
            if (criba[i])
                primos.add(i);
        }
        return primos;
    }

    public static List<Integer> divisores(int n){
        List<Integer> divisores= new ArrayList<>();
        int limit =(int) Math.sqrt(n);
        for (int i = 1; i <= limit; i++) {
            if (n % i ==0)
                divisores.add(i);
        }
        for (int i = divisores.size()-1; i > -1 ; i--) {
            int complemento = n / divisores.get(i);
            if (complemento != divisores.get(i))
                divisores.add(complemento);
        }
        return divisores;
    }

    public static int mcdEuclidesRec(int a, int b){
        //a deberia de ser mayor que b
        int r= a % b; //residuo
        if (r==0) return b;
        return mcdEuclidesRec(b,r);
    } //ahora lo mismo pero iterativo??

    public static int mcdEuclidesIter(int a, int b) {
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }

        return a;
    }

    public static int mcdEuclides(int a, int b, int c){
        if (a > b) {
            mcdEuclidesRec(mcdEuclidesRec(a,b),c);
        }else {
            mcdEuclidesRec(mcdEuclidesRec(b,a),c);
        }
        return mcdEuclidesRec(mcdEuclidesRec(a,b),c);
    }

    public static int mcmEuclides(int a, int b){
        return (a*b)/mcdEuclidesRec(a,b);
    }

    //modificar euclides que devuelva un objeto con los residuos x y y
    //cuando termine el algoritmo devolver residuo 1 con los numeros x e y
    // se ignora el ultimo paso
    //como empezar desde el penultimo

    //ecuación de Bézout
    private static int[] mcdEuclidesExtRec(int a, int b){
        int q = a/b;
        int r= a%b;
        if (r==0) return null; //no se guarda el ultimo resultado
        int[] arrayRec = mcdEuclidesExtRec(b,r);
        if (arrayRec==null) { //penultimo paso porque recibe null del caso base
            return new int[] {r,1, -q}; //uno para x 2 para y
        }
        int y= -q* arrayRec[2] + arrayRec[1];
        return new int[] {arrayRec[0],arrayRec[2], y}; //cualquier otro paso anterior
    }

    public static int[] mcdEuclidesExt(int a, int b){
//        intento de swap
        if (b>a){
            int aux=b;
            b=a;
            a=aux;
        }

        if (a%b==0) return new int[]{b,0,0};

        return mcdEuclidesExtRec(b,a);

    }

    public static void main(String[] args) {
        int[] values;
        values = new int[]{24,17,49,77,81,97};
        for (int value : values) {
            System.out.println(value+" es "+esPrimo(value));
        }
        List<Integer> primos= cribaEratostenes(100);
        System.out.println(primos);
        values = new int[]{12,20,36,81};
        for (int value : values) {
            System.out.println("divisores de "+value + ": "+ divisores(value));
        }

        System.out.println(mcdEuclidesRec(1275,270));
        System.out.println(mcdEuclidesRec(42,18));
        System.out.println(mcdEuclides(1,2,5));
        System.out.println(mcmEuclides(56,20));
        System.out.println(Arrays.toString(mcdEuclidesExtRec(7,5)));
        System.out.println(mcmEuclides(20,20));
    }
}
