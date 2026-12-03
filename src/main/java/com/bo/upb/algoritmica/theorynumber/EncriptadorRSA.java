package com.bo.upb.algoritmica.theorynumber;

import com.bo.upb.algoritmica.theorynumber.rsa.RSA;

import java.util.*;

public class EncriptadorRSA {
//    public static Map<Character,Integer> defineMapCodes(){}

    public static Map<Character, Integer> obtenerCodesMap() {
        Map<Character, Integer> codesMap = new HashMap<>();
        for (int i = 'A'; i < 'Z' + 1; i++) {
            int raiz = 'A';
            int nuevo = i + 1;
            codesMap.put((char) i, (nuevo - raiz) - 1);
        }
        codesMap.put(' ', 26);
        return codesMap;
    }

    public static String encriptar(String algo, Map<Character, Integer> codesMap) {
        char[] nuevo = algo.toCharArray();
        String result = "";
        for (char c : nuevo) {
            int convertido = codesMap.getOrDefault(c, 0);
            result += (convertido) + " ";
        }
        return result.trim();
    }

    public static String encriptar(String algo) {
        return encriptar(algo, obtenerCodesMap());
    }

    public static String desencriptar(String algo, Map<Character, Integer> codesMap) {
        String[] nuevo = algo.split(" ");
        int[] numeros = Arrays.stream(nuevo)
                .mapToInt(Integer::parseInt)
                .toArray();
        StringBuilder result = new StringBuilder();
        for (int num : numeros) {
            codesMap.entrySet()
                    .stream()
                    .filter(entrada -> entrada.getValue().equals(num))
                    .map(Map.Entry::getKey)
                    .findFirst()
                    .ifPresent(result::append);
        }
        return result.toString();
    }

    public static String desencriptar(String algo) {
        return desencriptar(algo, obtenerCodesMap());
    }

    public static int getE(int fiN) {
        List<Integer> primos = Primo.cribaEratostenes(fiN);
        primos = primos.stream().filter(p -> fiN % p != 0).toList();
        //return primos.get(0);
        int posRandom = new Random().nextInt(primos.size());
//            return primos.get(posRandom);
        return primos.get(1); //e = 5
    }

    public static int getD(int e, int fiN) {
        return InversoModular.inversoModular(e, fiN);
    }

    public static RSA getRSA(int p, int q) {
        int n = p * q;
        int fiN = (p - 1) * (q - 1);
        int e = getE(fiN);
        int d = getD(e, fiN);
        return new RSA(p, q, n, fiN, e, d);
    }

    public static int exRapidaRec(int b, int e, int extra, int m) {
        if (e == 1) return b * extra ;
        int divide;
        if (e % 2 == 1) {
            divide = exRapidaRec(b * b, e / 2, (int) b, m);
        } else {
            divide = exRapidaRec(b * b, e / 2, extra, m);
        }

        return divide % m;
    }

    public static int exModular(int b, int e, int m) {
        return exRapidaRec(b, e, 1, m);
    }

    public static int exRapidaIterativa(int b, int e, int m) {
        int extra = 1;

        while (e > 0) {
            if (e % 2 == 1)
                extra = (int) ((long) extra * b % m);

            b = (int) ((long) b * b % m);
            e = e / 2;
        }

        return extra;
    }

    public static String cifrar(String cadena, RSA rsa) {
        Map<Character, Integer> codesMap = obtenerCodesMap();
        char[] nuevo = cadena.toCharArray();
        String result = "";

        for (char c : nuevo) {
            int letra= codesMap.get(c);
            result += exModular(letra, rsa.getE(), rsa.getN()) + " ";
        }
        return result;
    }

    public static String descifrar(String cadena, RSA rsa) {
        Map<Character, Integer> codesMap = obtenerCodesMap();
        String[] nuevo = cadena.split(" ");
        int[] numeros = Arrays.stream(nuevo)
                .mapToInt(Integer::parseInt)
                .toArray();
//        System.out.println(Arrays.toString(numeros));
        String result= "";
        for (int numero : numeros) {
            int descifrado = exRapidaIterativa(numero, rsa.getD(), rsa.getN());
//            System.out.print(descifrado+" ");
            result += codesMap.entrySet()
                    .stream()
                    .filter(entrada -> entrada.getValue().equals(descifrado))
                    .map(Map.Entry::getKey)
                    .findFirst().orElse('?');
        }
        return result;
    }

    public static void main(String[] args) {
//            System.out.println(obtenerCodesMap());
        RSA rsa= getRSA(2,23);
        System.out.println(rsa);
        System.out.println(exRapidaRec(4,5,1,46));
        System.out.println(cifrar("HOLA MUNDO XYZ", rsa));
        System.out.println(cifrar("EZ", rsa));
        System.out.println(descifrar("17 38 5 0 36 18 10 27 13 38 36 23 24 9", rsa));
        System.out.println(descifrar("12 9", rsa));
        //17 38 5 0 36 18 10 27 13 38 36 23 24 9
    }
}

