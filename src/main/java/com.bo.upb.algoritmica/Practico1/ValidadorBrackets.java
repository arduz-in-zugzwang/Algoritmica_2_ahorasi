package com.bo.upb.algoritmica.Practico1;

public class ValidadorBrackets {

    public static void main(String[] args) {
        // Ejemplos del enunciado
        String[] ejemplos = {
                "(())()",
                "Tengase (que) puede haber otros simbolos.",
                "+(-():",
                ":)"
        };

        for (String ej : ejemplos) {
            System.out.println("\"" + ej + "\" -> " + brackets(ej));
        }
    }

    public static boolean brackets(String cadena) {
        int contador = 0;

        for (int i = 0; i < cadena.length(); i++) {
            char actual = cadena.charAt(i);

            if (actual == '(') {
                contador++;
            } else if (actual == ')') {
                contador--;
            }

            // Si el contador es negativo, significa que se cerró un
            // paréntesis que nunca se abrió (ejemplo: ":)")
            if (contador < 0) {
                return false;
            }
        }

        // Si al final el contador es 0, todo está balanceado
        return contador == 0;
    }
}
