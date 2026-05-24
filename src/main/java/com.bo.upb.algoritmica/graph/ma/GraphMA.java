package com.bo.upb.algoritmica.graph.ma;

import com.bo.upb.algoritmica.graph.la.GraphLA;

import java.util.*;

public class GraphMA {

    private String[] vertices;

    private int[][] mAdyacencia;

    private int n; //cantidad de vertices

//    public GraphMA(){
//        vertices=new String[10000];
//        mAdyacencia=new int[10000][10000];
//    }

    public GraphMA() {
        vertices = null;
        mAdyacencia = null;
    }


    public GraphMA(String... vertices) {
        this.vertices = vertices;
        this.mAdyacencia = new int[vertices.length][vertices.length];
    }

    public int getPosVertice(String vertice) {
        for (int i = 0; i < vertices.length; i++) {
            if (vertices[i].equals(vertice))
                return i;
        }
        return -1;
    }

    public void addAristas(String verticeOrigen, String... verticesDestinos) {
        int u = getPosVertice(verticeOrigen);
        if (u == -1) return;
        for (String verticesDestino : verticesDestinos) {
            int v = getPosVertice(verticesDestino);
            if (v == -1) continue;
            mAdyacencia[u][v] = 1;
        }
    }

    public void eliminarVertice(String vertice) {
        int pos = getPosVertice(vertice);
        if (pos == -1) return;

        String[] nuevosVertices = new String[vertices.length - 1];
        int[][] nuevaMatriz = new int[vertices.length - 1][vertices.length - 1];


        int idx = 0;
        for (int i = 0; i < vertices.length; i++) {
            if (i != pos) {
                nuevosVertices[idx++] = vertices[i];
            }
        }


        int fila = 0;
        for (int i = 0; i < mAdyacencia.length; i++) {
            if (i == pos) continue;
            int col = 0;
            for (int j = 0; j < mAdyacencia.length; j++) {
                if (j == pos) continue;
                nuevaMatriz[fila][col++] = mAdyacencia[i][j];
            }
            fila++;
        }

        vertices = nuevosVertices;
        mAdyacencia = nuevaMatriz;
    }

    public List<String> getAdyacentes(String vertice) {
        List<String> adyacentes = new ArrayList<>();
        int f = getPosVertice(vertice);

        if (f == -1) return adyacentes; // ✔ evitar error

        for (int c = 0; c < vertices.length; c++) {
            if (mAdyacencia[f][c] == 1) {
                adyacentes.add(vertices[c]);
            }
        }
        return adyacentes;
    }

    public int countAristas() {
        int contar=0;
        for (int i = 0; i < vertices.length; i++) {
            for (int j = 0; j < vertices.length; j++) {
                if (mAdyacencia[i][j]==1)
                    contar++;
            }
        }
        return contar;
    }

    public List<String> aqsa(String vertice) {
        List<String> resultado = new ArrayList<>();
        int c = getPosVertice(vertice);
        for (int i = 0; i < vertices.length; i++) {
            if (mAdyacencia[i][c] == 1) {
                resultado.add(vertices[i]);
            }

        }
        return resultado;
    }

    public boolean isNoDirigido() {
        for (int i = 0; i < vertices.length; i++) {
            for (int j = 0; j < vertices.length; j++) {
                if (!(mAdyacencia[i][j] == mAdyacencia[j][i]))
                    return false;

            }

        }
        return true;
    }

    public boolean esLineal(){
        for (int i = 0; i < vertices.length; i++) {
//            for (int j = 0; j < vertices.length; j++) {
                if (getAdyacentes(vertices[i]).size()>2)
                    return false;
//            }
        }
        return true;
    }

    private void dfs(int actual, boolean[] visitado) {
        visitado[actual] = true;

        for (int i = 0; i < vertices.length; i++) {
            if (mAdyacencia[actual][i] != -1 && !visitado[i]) {
                dfs(i, visitado);
            }
        }
    }

    public void print() {

        // imprimir encabezado
        System.out.print("   ");
        for (String vertice : vertices) {
            System.out.print(vertice + " ");
        }
        System.out.println();

        // imprimir filas
        for (int f = 0; f < vertices.length; f++) {

            // letra lateral
            System.out.print(vertices[f] + " ");

            // matriz
            for (int c = 0; c < vertices.length; c++) {
                System.out.print(mAdyacencia[f][c] + " ");
            }

            System.out.println();
        }
    }

    public int gradoVertice(String vertice){
        int origen=getPosVertice(vertice);
        if (origen == -1)
            return -1;
        int count=0;
        for (int c = 0; c < vertices.length; c++) {
            if (mAdyacencia[origen][c]==1)
                count++;
        }
        return count;
    }

        /// ESTRELLA
    public String encontrarCentro(){
        for (int i = 0; i < vertices.length; i++) {
            if (gradoVertice(vertices[i])== vertices.length-1)
                return vertices[i];
        }
        return null;
    }

    public static void main(String[] args) {

//        GraphMA g = new GraphMA("A", "B", "C", "D");
//        g.addAristas("A", "B", "C");
//        g.addAristas("B", "A");
//        g.addAristas("D", "A", "C", "D");
//        g.print();

        // Caso 1
        GraphMA h= new GraphMA("A", "D", "C", "B", "E");
        h.addAristas("A", "B");
        h.addAristas("B", "B", "C");
        h.addAristas("C", "D", "C");
        h.addAristas("D", "E");
        h.print();
//        System.out.println(h.getAdyacentes("B"));
//        System.out.println(h.gradoVertice("p"));
        System.out.println(h.countAristas());
        System.out.println("Es lineal si ono: "+h.esLineal());
//        h.eliminarVertice("D");
//        h.print();

//        GraphMA g = new GraphMA("1", "2", "3", "4");
//
//        g.addAristas("1", "2");
//        g.addAristas("2", "1");
//
//        g.addAristas("2", "3");
//        g.addAristas("3", "2");
//
//        g.addAristas("2", "4");
//        g.addAristas("4", "2");
//        g.print();
//        System.out.println(g.encontrarCentro());
    }
}
