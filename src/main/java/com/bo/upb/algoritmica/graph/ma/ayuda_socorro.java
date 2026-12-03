package com.bo.upb.algoritmica.graph.ma;
import java.util.*;

/**
 * ayuda_socorro
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class ayuda_socorro {
    //    public void eliminarAristasConVDestino(String verticeDestino) {
//    ESTA COSA ENTRA EN EL EXAMEN AYAYA QUE MIEDO
    //coo no hay remove en arreglo hay que hacerlo manualmente watajai
    ///matriz adyacencia, grafo cualquiera y recorrer camino <----- eso entra en el examen

    private String[] vertices;

    private int[][] mAdyacencia;

    public ayuda_socorro() {
        vertices = null;
        mAdyacencia = null;
    }

    public ayuda_socorro(String ...vertices) {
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

    public void addAristas(String verticeOrigen, String ...adyacentes) {
        int posVOrigen = getPosVertice(verticeOrigen);
        if (posVOrigen == -1)
            return;

        for (String adyacente : adyacentes) {
            int posAdyacente = getPosVertice(adyacente);
            if (posAdyacente == -1)
                continue;
            mAdyacencia[posVOrigen][posAdyacente] = 1;
        }
    }

    public int countAristas() {
        int count = 0;
        for (int f = 0; f < vertices.length; f++) {
            for (int c = 0; c < vertices.length; c++) {
                if (mAdyacencia[f][c] == 1)
                    count++;
            }
        }
        return count;
    }

    public List<String> getAdyacentes(String vertice) {
        int f = getPosVertice(vertice);
        List<String> adyacentes = new ArrayList<>();
        for (int c = 0; c < vertices.length; c++) {
            if (mAdyacencia[f][c] == 1)
                adyacentes.add(vertices[c]);
        }
        return adyacentes;
    }

    public List<String> aqsa(String vertice) {
        int c = getPosVertice(vertice);
        List<String> adyacentes = new ArrayList<>();
        for (int f = 0; f < vertices.length; f++) {
            if (mAdyacencia[f][c] == 1)
                adyacentes.add(vertices[f]);
        }
        return adyacentes;
    }

    public boolean isNoDirigido(){
        for (int f = 0; f < vertices.length; f++) {
            for (int c = 0; c < vertices.length; c++) {
                if(!(mAdyacencia[f][c] == mAdyacencia[c][f])){
                    return false;
                }
            }
        }
        return true;
    }

    public boolean existeArista(String origen, String destino) {
        int i = getPosVertice(origen);
        int j = getPosVertice(destino);
        if (i == -1 || j == -1) return false;
        return mAdyacencia[i][j] != -1;
    }

    public boolean esSimetrico() {
        for (int i = 0; i < mAdyacencia.length; i++) {
            for (int j = 0; j < mAdyacencia.length; j++) {
                if (mAdyacencia[i][j] != mAdyacencia[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean esConexo() {
        boolean[] visitado = new boolean[vertices.length];
        int inicio = 0;
        while (inicio < vertices.length && vertices[inicio] == null) inicio++;
        if (inicio == vertices.length) return false;

        Queue<Integer> cola = new LinkedList<>();
        cola.add(inicio);
        visitado[inicio] = true;

        while (!cola.isEmpty()) {
            int actual = cola.poll();
            for (int i = 0; i < vertices.length; i++) {
                if (mAdyacencia[actual][i] != -1 && !visitado[i]) {
                    cola.add(i);
                    visitado[i] = true;
                }
            }
        }

        for (int i = 0; i < vertices.length; i++) {
            if (vertices[i] != null && !visitado[i]) return false;
        }
        return true;
    }

    public boolean hayCamino(String origen, String destino) {
        int ini = getPosVertice(origen);
        int fin = getPosVertice(destino);
        if (ini == -1 || fin == -1) return false;

        boolean[] visitado = new boolean[vertices.length];
        Queue<Integer> cola = new LinkedList<>();
        cola.add(ini);
        visitado[ini] = true;

        while (!cola.isEmpty()) {
            int actual = cola.poll();
            if (actual == fin) return true;

            for (int i = 0; i < vertices.length; i++) {
                if (mAdyacencia[actual][i] != -1 && !visitado[i]) {
                    cola.add(i);
                    visitado[i] = true;
                }
            }
        }
        return false;
    }

    public List<String> caminoMasCorto(String origen, String destino) {
        int ini = getPosVertice(origen);
        int fin = getPosVertice(destino);
        if (ini == -1 || fin == -1) return null;

        int[] padre = new int[vertices.length];
        Arrays.fill(padre, -1);
        boolean[] visitado = new boolean[vertices.length];
        Queue<Integer> cola = new LinkedList<>();
        cola.add(ini);
        visitado[ini] = true;

        while (!cola.isEmpty()) {
            int actual = cola.poll();
            if (actual == fin) break;
            for (int i = 0; i < vertices.length; i++) {
                if (mAdyacencia[actual][i] != -1 && !visitado[i]) {
                    cola.add(i);
                    visitado[i] = true;
                    padre[i] = actual;
                }
            }
        }

        if (!visitado[fin]) return null;

        List<String> camino = new ArrayList<>();
        for (int i = fin; i != -1; i = padre[i]) {
            camino.add(0, vertices[i]);
        }
        return camino;
    }

    public List<String> caminoMasCorto1(String origen, String destino) {
        int ini = getPosVertice(origen);
        int fin = getPosVertice(destino);
        if (ini == -1 || fin == -1) return null;

        boolean[] visitado = new boolean[vertices.length];
        int[] padre = new int[vertices.length];
        Arrays.fill(padre, -1);

        dfsCamino(ini, fin, visitado, padre);

        if (!visitado[fin]) return null;

        List<String> camino = new ArrayList<>();
        for (int i = fin; i != -1; i = padre[i]) {
            camino.add(0, vertices[i]);
        }
        return camino;
    }

    private void dfsCamino(int actual, int fin, boolean[] visitado, int[] padre) {
        visitado[actual] = true;
        if (actual == fin) return;  // llegamos, parar

        for (int i = 0; i < vertices.length; i++) {
            if (mAdyacencia[actual][i] != -1 && !visitado[i]) {
                padre[i] = actual;
                dfsCamino(i, fin, visitado, padre);
                if (visitado[fin]) return;  // si ya encontró el destino, no seguir
            }
        }
    }

    public int distanciaMinima(String origen, String destino) {
        List<String> camino = caminoMasCorto(origen, destino);
        if (camino == null) return -1;
        return camino.size() - 1;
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

    public int countParejas() {
        int n = vertices.length;
        int parejas = 0;

        for (int u = 0; u < n; u++) {
            for (int v = u + 1; v < n; v++) {
                if (mAdyacencia[u][v] != 0) {

                    int gradoU = 0;
                    for (int k = 0; k < n; k++) {
                        if (mAdyacencia[u][k] != 0) gradoU++;
                    }

                    int gradoV = 0;
                    for (int k = 0; k < n; k++) {
                        if (mAdyacencia[v][k] != 0) gradoV++;
                    }

                    if (gradoU == 1 && gradoV == 1) {
                        parejas++;
                    }
                }
            }
        }
        return parejas;
    }

    public boolean esConexo1() {
        boolean[] visitado = new boolean[vertices.length];

        int inicio = 0;
        while (inicio < vertices.length && vertices[inicio] == null) inicio++;
        if (inicio == vertices.length) return false;

        dfs(inicio, visitado);

        for (int i = 0; i < vertices.length; i++) {
            if (vertices[i] != null && !visitado[i]) return false;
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
        for (int f = 0; f < vertices.length; f++) {
            System.out.println(Arrays.toString(mAdyacencia[f]));
        }
    }

    public static void main(String[] args) {
        ayuda_socorro g = new ayuda_socorro("A", "B", "C", "D");
        g.addAristas("A", "B", "C");
        g.addAristas("B", "A");
        g.addAristas("D", "A", "C", "D");
        g.print();
//
//        System.out.println("cantAristas: " + g.countAristas());
//        System.out.println("adyacentes: " + g.getAdyacentes("A"));
//        System.out.println("aqsa: " + g.aqsa("A"));

//        ayuda_socorro g = new ayuda_socorro("A", "B", "C", "D");
//        g.addAristas("A","B","C");
//        g.addAristas("B","A","D");
//        g.addAristas("C","A","D");
//        g.addAristas("D","B");
//        g.print();
//        System.out.println("Es no dirigido : " + g.isNoDirigido() );
        System.out.println("---------------------------------------------------");
//        g.eliminarVertice("B");
//        g.print();
    }
}