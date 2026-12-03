package com.bo.upb.algoritmica.tareas;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Cripto {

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

    public static void main(String[] args) {
//        Map<Character, Integer> codesMap = obtenerCodesMap();

        System.out.println(encriptar("GOOD"));
        System.out.println(desencriptar("6 14 14 3"));
        System.out.println(desencriptar("25 4 17 14 26 7"));
    }
}
