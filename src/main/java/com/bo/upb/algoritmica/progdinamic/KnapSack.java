package com.bo.upb.algoritmica.progdinamic;

import com.bo.upb.algoritmica.progdinamic.knapsack.Article;

import java.util.Arrays;
import java.util.List;

public class KnapSack {
    public static void combinaciones(String[] values, int pos, String path){
        //para este algoritmo se evita la repeticion porque son valores únicos
        // A B y B A son lo mismo
        System.out.println(path);
        for (int i = pos; i < values.length; i++) {
            combinaciones(values, i+1, path + values[i] + " ");
        }
    }

    public static int maximoBeneficio(List<Article> articles, int espacio ){
        return maximoBeneficioRec(articles,0, espacio);
    }

    public static int maximoBeneficioRec(List<Article> articles, int pos, int espacio ){
        if (espacio ==0 || pos == articles.size())
            return 0;

        int maxBeneficio =0;
        for (int i = pos; i < articles.size(); i++) {
            if (articles.get(i).getEspacio() <= espacio) { //para usar valores aceptados dentro del espacio
                int beneficioResult = maximoBeneficioRec(articles, i + 1, espacio - articles.get(i).getEspacio());
                beneficioResult += articles.get(i).getBeneficio();
                maxBeneficio = Math.max(maxBeneficio, beneficioResult);
                //se actualiza de abajo hacia arriba
            }
        }
        return maxBeneficio;
        //ver como devolver la maxima combinacion posible (path?)
        // realizar la memorizacion (debería de ser como matriz???)
        // para cuando se halle eso sea ee punto de partida
    }

    public static int maximoBeneficioMemo(List<Article> articles, int espacio) {
        int[][] memo = new int[articles.size() + 1][espacio + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        int total = maximoBeneficioRecMemo(articles, 0, espacio, memo);
        imprimirMejorCamino(articles, memo, espacio);
        return total;
    }

    // Devuelve el valor de un estado, tratando los casos base como 0
    private static int valor(List<Article> articles, int[][] memo, int pos, int espacio) {
        if (espacio == 0 || pos == articles.size())
            return 0;
        return memo[pos][espacio];
    }

    public static void imprimirMejorCamino(List<Article> articles, int[][] memo, int espacioTotal) {
        int pos = 0;
        int espacio = espacioTotal;
        boolean encontrado = true;

        while (espacio > 0 && pos < articles.size() && encontrado) {
            encontrado = false;
            for (int i = pos; i < articles.size(); i++) {
                Article a = articles.get(i);
                if (a.getEspacio() <= espacio) {
                    int siguiente = valor(articles, memo, i + 1, espacio - a.getEspacio());
                    if (a.getBeneficio() + siguiente == valor(articles, memo, pos, espacio)) {
                        System.out.println(a.getNombre() + " beneficio: " + a.getBeneficio()
                                + " espacio: " + a.getEspacio());
                        pos = i + 1;
                        espacio -= a.getEspacio();
                        encontrado = true;
                        break;
                    }
                }
            }
        }
    }

    public static int maximoBeneficioRecMemo(List<Article> articles, int pos, int espacio, int[][] memo ) {
        if (espacio == 0 || pos == articles.size())
            return 0;

        if (memo[pos][espacio] != -1)
            return memo[pos][espacio];

        int maxBeneficio = 0;
        for (int i = pos; i < articles.size(); i++) {
            if (articles.get(i).getEspacio() <= espacio) {
                int beneficioResult = maximoBeneficioRecMemo(articles, i + 1, espacio - articles.get(i).getEspacio(), memo);
                beneficioResult += articles.get(i).getBeneficio();
                maxBeneficio = Math.max(maxBeneficio, beneficioResult);
//                System.out.println(articles.get(i).getNombre()+ " beneficio: "+ articles.get(i).getBeneficio() +
//                        " espacio: "+articles.get(i).getEspacio());
            }
        }

        memo[pos][espacio] = maxBeneficio;
        return maxBeneficio;
        //ver como devolver la maxima combinacion posible (path?)
        // realizar la memorizacion (debería de ser como matriz???)
        // para cuando se halle eso sea ee punto de partida
    }

    public static void main(String[] args) {
//        String[] values= {"A","B","C","D","E"};
//        combinaciones(values, 0, "");

        List<Article> articles = Arrays.asList(
                new Article("Aseo", 10, 5)
                , new Article("Osito", 4, 3)
                , new Article("Alimentos", 20, 15)
                , new Article("Video Juegos", 6, 3)
                , new Article("Platos y Cubiertos", 8, 4)
                , new Article("Abrelatas", 1, 1)
                , new Article("Libro", 15, 9)
                , new Article("Telefono", 2, 2)
                , new Article("Encendedor", 6, 3)
                , new Article("Reloj", 5, 3)
                , new Article("Navaja", 10, 4)
                , new Article("Ropa", 10, 7)
        );

//        System.out.println(maximoBeneficio(articles,30));
        System.out.println(maximoBeneficioMemo(articles,30));

    }
}
