package com.bo.upb.algoritmica.graph.la;

import com.bo.upb.algoritmica.tree.generic.NarioTree;

import java.math.BigDecimal;
import java.util.*;
import java.util.regex.Pattern;

/**
 * GraphLA
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class GraphLA {
    private static List<Vertice> vertices;

    public GraphLA() {
        this.vertices = new ArrayList<>();

        // vertices                         List
        // vertices.get(0)                  Vertice
        // vertices.get(0).getValue()       String
        // vertices.get(0).getAristas()     List
        // vertices.get(0).getAristas().get(0)      Arista
        Arista a = vertices.get(0).getAristas().get(0);
        // a.getPeso()                      Double
        // a.getDestino()                   Vertice

        // iterar lo vertices
        for (Vertice vertex : vertices) {
            String value = vertex.getValue();
        }

        // iterar las aristas
        for (Vertice vertex : vertices) {
            for (Arista arista : vertex.getAristas()) {
                String valorDestino = arista.getDestino().getValue();
                Double peso = arista.getPeso();
            }
        }

        // iterar las aristas del primer vertice
        for (Arista arista : vertices.get(0).getAristas()) {
            String valorDestino = arista.getDestino().getValue();
            Double peso = arista.getPeso();
        }
    }

    public GraphLA(String ...vertices) {
        this.vertices = new ArrayList<>();
        for (String vertex : vertices) {
            if (!existVertice(vertex))
                this.vertices.add(new Vertice(vertex));
        }
    }

    public void addAristas(String origen, String ... destinos) {
        Vertice vOrigen = getVertice(origen);
        if (vOrigen == null)
            return;
        String destino;
        Double peso;
        for (String destinoPeso : destinos) {
            destino = destinoPeso;
            peso = null;
            if (destinoPeso.contains("|")) {
                String[] array = destinoPeso.split(Pattern.quote("|"));
                destino = array[0];
                peso = Double.parseDouble(array[1]);
            }

            Vertice vDestino = getVertice(destino);
            if (vDestino == null) continue;

            if (vOrigen.existArista(destino))
                continue;
            vOrigen.getAristas().add(new Arista(vDestino, peso));
        }
    }

    // destinos: ["A", "B", ...]
    // destinos: ["A|2", "B|5", ...]
    public void addAristasBI(String origen, String ...destinos) {
        Vertice vOrigen = getVertice(origen);
        if (vOrigen == null)
            return;
        String destino;
        Double peso;
        for (String destinoPeso : destinos) {
            destino = destinoPeso;
            peso = null;
            if (destinoPeso.contains("|")) {
                String[] array = destinoPeso.split(Pattern.quote("|"));
                destino = array[0];
                peso = Double.parseDouble(array[1]);
            }

            Vertice vDestino = getVertice(destino);
            if (vDestino == null) continue;

            if (vOrigen.existArista(destino))
                continue;
            vOrigen.getAristas().add(new Arista(vDestino, peso));

            if (vDestino.existArista(origen))
                continue;
            vDestino.getAristas().add(new Arista(vOrigen, peso));
        }
    }

    public boolean existVertice(String vertice) {
        for (Vertice vertex : vertices) {
            if (vertex.getValue().equalsIgnoreCase(vertice))
                return true;
        }
        return false;
    }

    public static Vertice getVertice(String vertice) {
        for (Vertice vertex : vertices) {
            if (vertex.getValue().equalsIgnoreCase(vertice))
                return vertex;
        }
        return null;
    }

    public void addVertices(String...vertices){
        for(String value:vertices){
            this.vertices.add(new Vertice(value));
        }
    }

    public void removeVertice(String vertice) {
        Vertice v = getVertice(vertice);
        if (v == null)
            return;

        // eliminacion aristas con destino igual a vertice
        for (Vertice vertex : vertices) {
            for (int i = 0; i < vertex.getAristas().size(); i++) {
                Arista arista = vertex.getAristas().get(i);
                if (arista.getDestino().getValue().equalsIgnoreCase(vertice)) {
                    vertex.getAristas().remove(i);
                    i--;
                }
            }
        }

        //eliminacion vertice
        for (int i = 0; i < vertices.size(); i++) {
            if (vertices.get(i).getValue().equalsIgnoreCase(vertice)) {
                vertices.remove(i);
                return;
            }
        }
    }

    public void print() {
        for (Vertice vertice : vertices) {
            String line = (vertice.isMarcado() ? "." : " ")
                    + "[" + vertice.getValue() + "]";
            for (Arista arista : vertice.getAristas()) {
                line += " -> " + arista.getDestino().getValue()+"|"+arista.getPeso();
            }
            System.out.println(line);
        }
    }

    // implementar metodo contarAristas
    public int contarAristas() {
        int cantidad=0;

        for (Vertice vertex : vertices) {
            cantidad+= vertex.getAristas().size(); //10
        }

        return cantidad;

    }

    public List<String> obtenerSolitarios() {
        return null;
    }

    public boolean esGrafoNoDirigido() {
        return false;
    }

    public static void desmarcarTodos() {
        for (Vertice vertex : vertices) {
            vertex.setMarcado(false);
        }
    }

    public void dfs() {
        desmarcarTodos();
        for (Vertice vertex : vertices) {
            if (!vertex.isMarcado()) {
                //System.out.println("dfsRec iniciara desde: " + vertex.getValue());
                dfsRec(vertex);
            }
        }
    }
    private void dfsRec(Vertice v) {
        //System.out.println("dfsRec: " + v.getValue());
        v.setMarcado(true);
        for (Arista arista : v.getAristas()) {
            if (!arista.getDestino().isMarcado()) {
                dfsRec(arista.getDestino());
            }
        }
    }

    public boolean hayCamino(String vertice1, String vertice2) {
        return true;
    }

    public boolean estanTodosJuntos() {
        return false;
    }

    public boolean hayCircuitoCompleto() {
        desmarcarTodos();
        Vertice verticeInicial = vertices.get(0);
        return hayCircuitoCompletoRec(verticeInicial, verticeInicial, 0);
    }

    private boolean hayCircuitoCompletoRec(Vertice actual, Vertice verticeInicial, int count) {
        System.out.println("actual: " + actual.getValue() + ", count: " + count);
//        if (actual == verticeInicial) {
//            if (actual.isMarcado()) {
//                return count == vertices.size();
//            }
//        }
        actual.setMarcado(true);
        for (Arista arista : actual.getAristas()) {
            //if (arista.getDestino().getValue().equalsIgnoreCase(actual.getValue()))
            if (arista.esBucle(actual))
                continue;
            if (arista.getDestino() == verticeInicial) {
                System.out.println("destino inicial 0. count: " + count);
                if (count + 1 == vertices.size()) {
                    actual.setMarcado(false);
                    return true;
                }
            }
            if (!arista.getDestino().isMarcado()) {
                boolean hayCiruitoComp = hayCircuitoCompletoRec(arista.getDestino(), verticeInicial, count + 1);
                if (hayCiruitoComp) {
                    actual.setMarcado(false);
                    return true;
                }
            }
        }
        actual.setMarcado(false);
        return false;
    }

    public int countCaminoMasLargo(String origen, String destino) {
        Vertice vOrigen = getVertice(origen);
        Vertice vDestino = getVertice(destino);
        if (vOrigen == null || vDestino == null)
            return -1;

        desmarcarTodos();
        return countCaminoMasLargoRec(vOrigen, vDestino, 0);
    }

    private int countCaminoMasLargoRec(Vertice actual, Vertice destino, int count) {
        if (actual == destino) {
            return 0;
        }
        actual.setMarcado(true);
        int maximo = -1;
        for (Arista arista : actual.getAristas()) {
            if (!arista.getDestino().isMarcado()) {
                int countRec = countCaminoMasLargoRec(arista.getDestino(), destino, count + 1);
                if (countRec > maximo)
                    maximo = countRec;
            }
        }
        actual.setMarcado(false);
        return maximo == -1 ? -1 : maximo + 1;
    }

    public void dijktra(String origen) {
        Vertice vActual = getVertice(origen);
        if (vActual == null)
            return;
        desmarcarTodos();

        vActual.setValuesDijkstra(0.0, "-", 0);
        Vertice v;
        while (vActual != null) {
            for (Arista arista : vActual.getAristas()) {
                if (!arista.getDestino().isMarcado()) {
                    v = arista.getDestino();
                    Double newPA = vActual.getDijPesoAcumulado() + arista.getPeso();
                    if (v.getDijPesoAcumulado() == null || newPA < v.getDijPesoAcumulado())
                        v.setValuesDijkstra(newPA, vActual.getValue(), vActual.getDijLongitud() + 1);
                }
            }
            vActual.setMarcado(true);
            vActual = verticeMenorPesoAcum();
        }
    }

    private Vertice verticeMenorPesoAcum() {
        Vertice menor = null;

        for (Vertice vertex : vertices) {
            if (!vertex.isMarcado() &&
                    vertex.getDijPesoAcumulado() != null) { // El vertice debe tener un peso acum conocido
                if (menor == null ||
                        vertex.getDijPesoAcumulado() < menor.getDijPesoAcumulado()) { // si todavia no tenemos un menor, guardamos el primero
                    //si ya tenemos uno, conservamos el menor comparando el actual con el menor.
                    menor = vertex;
                }
            }
        }
        return menor;
    }

    // para F, retornar [A, C, D, F]
    public List<String> getCaminoDijkstra(String destino) {
        return null;
    }

    public void dfs(Vertice v){ //Node node
        v.setMarcado(true);
        for (Arista arista : v.getAristas()) {
            if (!arista.getDestino().isMarcado())
                dfs(arista.getDestino());
        }
    }

    //ES: Entrantes y salientes
    public void dfsES(Vertice v){
        v.setMarcado(true);
        for (Arista arista:v.getAristas()){
            if(!arista.getDestino().isMarcado())
                dfsES(arista.getDestino());
            List<Vertice> aqsa=aqsaNoMarcados(v.getValue());
            for (Vertice w : aqsa) {
                if(!w.isMarcado()){
                    dfs(w);
                }
            }
        }
    }

    public List<Vertice> aqsaNoMarcados(String valueDestino){
        List<Vertice> result=new ArrayList<>();
        for (Vertice v : vertices) {
            if(!v.isMarcado()){
                for (Arista arista : v.getAristas()) {
                    if(arista.getDestino().getValue().equals(valueDestino)){
                        result.add(v);
                        break;
                    }
                }
            }
        }
        return result;
    }

    @Override
    public String toString() {
        String result = "";
        String lineStr;
        for (Vertice v : vertices) {
            lineStr = (v.isMarcado() ? "." : " ")+"["+v.getValue()+"]";
            for (Arista a : v.getAristas()) {
                lineStr += " -> " + a.getDestino().getValue()
                        + (a.getPeso() != null ? "|" + new BigDecimal(a.getPeso()).toPlainString() : "")
                        + (a.isMarcado() ? "." :  "");
            }
            result += lineStr + "\n";
        }
        return result;
    }

    public void desmarcarVertices(){
        for (Vertice actual : vertices) {
            actual.setMarcado(false);
        }
    }

    public void desmarcarAristas(){
        for (Vertice actual : vertices) {
            for (Arista arista : actual.getAristas()) {
                arista.setMarcado(false);
            }
        }
    }

    public static void desmarcarTodosAristas() {
        for (Vertice vertex : vertices) {
            for (Arista arista : vertex.getAristas()) {
                arista.setMarcado(false);
            }
        }
    }

    public static Vertice prim() {
        desmarcarTodos();
        desmarcarTodosAristas();

        Vertice initial = vertices.get(1);
        initial.setMarcado(true);
        for (int i = 0; i < vertices.size() - 1; i++) {
            Arista arista = getAristaMenorPeso();
            arista.setMarcado(true);
            arista.getDestino().setMarcado(true);
        }
        return initial;
    }

    public static NarioTree<String> getArbolPrim(Vertice inicial){
//        inicial= prim();
        NarioTree<String> nuevo = new NarioTree<>();
        for (Vertice vertex : vertices) {
            for (Arista arista : vertex.getAristas()) {
//                if (arista.isMarcado())
                    vertex = prim();
                nuevo.putChildren(vertex.getValue());
            }
        }
        return nuevo;
    }

    public static Arista getAristaMenorPeso(){
        Arista menor = null;
        for (Vertice v : vertices) {
            if(v.isMarcado()){
                for (Arista arista : v.getAristas()) {
                    if(!arista.isMarcado() && !arista.getDestino().isMarcado()){
                        if(menor==null || arista.getPeso()< menor.getPeso()){
                            menor=arista;
                        }
                    }
                }
            }
        }
        return menor;
    }

    //FORD FULLKERSON
    public int flujoMaximo(String valueSource, String valueTarget) {
        Vertice source = getVertice(valueSource);
        Vertice target = getVertice(valueTarget);
        if (source == null || target == null)
            return -1;

        copiarPesoaPesoAux();
        int result = 0;

        List<Arista> camino = getAristasMayorPesoFF(source, target);
        while (!camino.isEmpty()) {
            // 1. cuello de botella: la menor capacidad residual del camino
            double cuelloBotella = Double.MAX_VALUE;
            for (Arista a : camino) {
                cuelloBotella = Math.min(cuelloBotella, a.getPesoAux());
            }

            // 2. restar el flujo enviado a cada arista del camino
            for (Arista a : camino) {
                a.setPesoAux(a.getPesoAux() - cuelloBotella);
            }

            // 3. acumular
            result += (int) cuelloBotella;

            camino = getAristasMayorPesoFF(source, target);
        }
        return result;
    }

    private static List<Arista> getAristasMayorPesoFF(Vertice actual, Vertice target) {
        List<Arista> aristasOrdenadasDesc = actual.getAristas().stream()
                .sorted(Comparator.comparing(Arista::getPesoAux).reversed())
                .toList();
        List<Arista> result = new ArrayList<>();
        for (Arista arista : aristasOrdenadasDesc) {
            if (arista.getPesoAux().equals(0.0))
                continue;

            if (arista.getDestino() == target) {
                result.add(arista);
                return result;
            }
            List<Arista> aristasRec = getAristasMayorPesoFF(arista.getDestino(), target);
            if (aristasRec.isEmpty())
                continue;

            aristasRec.add(0, arista);
            return aristasRec;
        }
        return result;
    }

    private static void copiarPesoaPesoAux() {
        List<Arista> aristasLista = new ArrayList<>();
        for (Vertice v : vertices) {
            for (Arista a : v.getAristas()) {
                a.setPesoAux(a.getPeso());
                aristasLista.add(a);
            }
        }
    }

    public static boolean generaCircuito(String v1, String v2) {
        Vertice a = getVertice(v1);
        Vertice b = getVertice(v2);
        desmarcarTodos();
        a.setMarcado(true);

        for (Arista arista : a.getAristas()) {
            if (arista.isMarcado() && arista.getDestino()!=b) {
                if (hayCaminoMarcado(arista.getDestino(), b)) return true;
            }
        }
        return false;
    }

    private static boolean hayCaminoMarcado(Vertice actual, Vertice destino) {
        if (actual == destino) return true;
        actual.setMarcado(true);
        for (Arista arista : actual.getAristas()) {
            if (arista.isMarcado() && !arista.getDestino().isMarcado()) {
                if (hayCaminoMarcado(arista.getDestino(), destino)) return true;
            }
        }
        return false;
    }

    //YA LO CORREGI EN circuitoRec
    public static boolean existeCircuitoCompleto(String v1, String elMismo, int aux, int cantidad){
        Vertice ver1= getVertice(v1);
        Vertice loMismo= getVertice(elMismo);
//        int marcar=0;

        for (Arista arista : ver1.getAristas()) {
            if (!arista.isMarcado()) {
                arista.setMarcado(true);
//                aux++;
                //aux +1 en caso recursivo
                // preguntar si lo recursivo da true
                boolean existe= existeCircuitoCompleto(arista.getDestino().getValue(),
                        ver1.getValue(), aux+1, cantidad);
                if (existe) arista.setMarcado(true);
            }
            if (arista.getDestino()== loMismo) return true;
        }
        if (cantidad == aux) return true;

        return false;
    }

    public static int cantAristas(){
        int cantidad=0;

        for (Vertice vertex : vertices) {
            cantidad+= vertex.getAristas().size(); //10
        }

        return cantidad;
    }

    public static boolean existeCircuitoCompletoMasc(String v1){
        Vertice ejercicio= getVertice(v1);
        desmarcarTodosAristas();
        return circuitoRec(ejercicio,ejercicio,0,cantAristas());
    }

    private static boolean circuitoRec(Vertice actual, Vertice inicio, int usadas, int total) {
        if (actual == inicio && usadas == total) return true;

        for (Arista arista : actual.getAristas()) {
            if (!arista.isMarcado()) {
                arista.setMarcado(true);
                boolean recorrer= circuitoRec(arista.getDestino(),inicio,usadas+1,total);
                if (recorrer) {
                    return true;
                } else {
                    arista.setMarcado(false);
                }
            }
        }
        return false;
    }

    public static boolean asignarPesos(String v1){
        Vertice ejercicio= getVertice(v1);
        desmarcarTodosAristas();
        return circuitoRecPeso(ejercicio,ejercicio,0,cantAristas(),0);
    }

    private static boolean circuitoRecPeso(Vertice actual, Vertice inicio, int usadas, int total,int peso) {
        if (actual == inicio && usadas == total) return true;

        for (Arista arista : actual.getAristas()) {
            if (!arista.isMarcado()) {
                arista.setPeso((double) peso+1);
                arista.setMarcado(true);
                boolean recorrer= circuitoRecPeso(arista.getDestino(),inicio,usadas+1,total,peso+1);
                if (recorrer) {
                    return true;
                } else {
//                    peso=0;
                    arista.setPeso((double) peso);
                    arista.setMarcado(false);
                }
            }
        }
        return false;
    }

//    public static Vertice asignarPesos(){
//        desmarcarTodos();
//        desmarcarTodosAristas();
//
//        Vertice initial = vertices.get(1);
//        initial.setMarcado(true);
//        for (int i = 0; i < vertices.size() - 1; i++) {
//            Arista arista = getAristaMenorPeso();
//            arista.setMarcado(true);
//            arista.getDestino().setMarcado(true);
//        }
//        return initial;
//    }

//    public static NarioTree<String> getPesos(Vertice inicial){
////        inicial= prim();
//        NarioTree<String> nuevo = new NarioTree<>();
//        for (Vertice vertex : vertices) {
//            for (Arista arista : vertex.getAristas()) {
////                if (arista.isMarcado())
//                vertex = asignarPesos();
//                nuevo.putChildren(vertex.getValue());
//            }
//        }
//        return nuevo;
//    }

    public void marcarAristasBI(String origen, String destino) {
        Vertice vOrigen = getVertice(origen);
        Vertice vDestino = getVertice(destino);
        if (vOrigen == null)
            return;

        for (Arista arista : vOrigen.getAristas()) {
            if (arista.getDestino().equals(vDestino)) {
                arista.setMarcado(true);
            }
        }

        for (Arista arista : vDestino.getAristas()) {
            if (arista.getDestino().equals(vOrigen)) {
                arista.setMarcado(true);
            }
        }
    }

    public static boolean hayCicloMarcado() {
        desmarcarTodos(); //desmarca solamente vertices
        for (Vertice vertex : vertices) {
//            for (Arista arista : vertex.getAristas()) {
            if (!vertex.isMarcado())
                if (cicloRec(vertex, null)) return true;
//            }
        }
        return false;
    }

    private static boolean cicloRec(Vertice actual, Vertice padre) {
        actual.setMarcado(true);
        for (Arista arista : actual.getAristas()) {
            if (arista.isMarcado()) {
                Vertice vecino = arista.getDestino();
                if (vecino == padre) continue;
                if (vecino.isMarcado()) return true;
                if (cicloRec(vecino,actual)) return true;
            }
        }
        return false;
    }

    //para unidireccionales
    public static void invertirMarcados(Vertice v){
//        for (Vertice vertex : vertices) {
            for (Arista arista : v.getAristas()) {
                if (arista.isMarcado()) {
                    arista.setMarcado(false);
                } else {
                    arista.setMarcado(true);
                }
            }
//        }
    }

    public static void invertirMarcadosRec(){
        for (Vertice vertex : vertices) {
            invertirMarcados(vertex);
        }
    }

    //agregar vertice
    public void addVertice(String vertice){
        if (!existVertice(vertice))
            this.vertices.add(new Vertice(vertice));
    }

    public int getCantVertices(){
//        return this
        return this.vertices.size();
    }

    public Vertice getVertice(int pos){
        return vertices.get(pos);
    }

    // Método público: recibe Strings, valida, limpia marcas y delega
    public List<Arista> getShortWay(String source, String target) {
        Vertice origen = getVertice(source);
        Vertice destino = getVertice(target);
        if (origen == null || destino == null) return null;

        desmarcarVertices();
        return getShortWay(origen, destino);
    }

    // Método recursivo: mejor camino desde 'actual' hasta 'target'
// Devuelve null si no hay camino válido; lista vacía si actual == target
    private List<Arista> getShortWay(Vertice actual, Vertice target) {
        if (actual == target)
            return new ArrayList<>();

        actual.setMarcado(true);          // está en el camino actual
        List<Arista> mejor = null;

        for (Arista arista : actual.getAristas()) {
            // se descarta la arista de peso 0 y las que vuelven a un vértice del camino actual
            if (arista.getPeso() == 0 || arista.getDestino().isMarcado())
                continue;

            List<Arista> camino = getShortWay(arista.getDestino(), target);
            if (camino == null)           // ese vecino no llega al destino
                continue;

            camino.add(0, arista);        // la arista usada va al inicio

            if (mejor == null || camino.size() < mejor.size())
                mejor = camino;           // con '<' se queda el primero en caso de empate
        }

        actual.setMarcado(false);         // al volver, deja de estar en el camino actual
        return mejor;
    }

    public void addAristasPesos(String valueOrigen, String... destinosPesos) {
        Vertice origen = getVertice(valueOrigen);
        if (origen == null) return;

        for (String destinoPeso : destinosPesos) {
            String[] array = destinoPeso.split(Pattern.quote("|"));
            Vertice destino = getVertice(array[0]);
            if (destino == null) continue;
            origen.getAristas().add(new Arista(destino, Double.parseDouble(array[1])));
        }
    }

    public static void main(String[] args) {
        GraphLA g;

        // PRIM
//        g = new GraphLA("A", "B", "C", "D", "E", "F", "G");
//        g.addAristasBI("A", "B|5", "C|8", "D|7");
//        g.addAristasBI("B", "D|9", "F|3");
//        g.addAristasBI("C", "D|6", "G|4");
//        g.addAristasBI("D", "E|3", "F|6", "G|5");
//        g.addAristasBI("E", "F|5", "G|9");
//        g.prim();
//        System.out.println(g);

//        g = new GraphLA("A", "B", "C", "D", "E", "F", "G", "H");
//        g.addAristas("A", "B|8", "C|5", "D|9");
//        g.addAristas("B", "E|9");
//        g.addAristas("C", "B|3", "F|4");
//        g.addAristas("D", "C|6", "G|2");
//        g.addAristas("E", "F|3", "H|8");
//        g.addAristas("F", "H|5");
//        g.addAristas("G", "F|2", "H|9");
//        System.out.println("Flujo Maximo: " + g.flujoMaximo("A", "H"));
//        System.out.println();
//        System.out.println("--------------");

        //1
//        GraphLA g1 = new GraphLA("1", "2", "3", "4", "5", "6");
//        g1.addAristas("1", "4", "6");
//        g1.addAristas("2", "1");
//        g1.addAristas("3", "2", "1");
//        g1.addAristas("4", "3", "6");
//        g1.addAristas("5", "4");
//        g1.addAristas("6", "3", "5");
        //participacion
        GraphLA g1 = new GraphLA("A", "B", "C", "D", "E", "F");
        g1.addAristas("A","B","C");
        g1.addAristas("B","C");
        g1.addAristas("C", "D","F");
        g1.addAristas("D","A","E");
        g1.addAristas("E","F");
        g1.addAristas("F","A","D");


        System.out.println(g1);

//        System.out.println(existeCircuitoCompletoMasc("1"));
        System.out.println(existeCircuitoCompletoMasc("A"));
        System.out.println(asignarPesos("A"));
        System.out.println(g1);

//        //2
//        GraphLA g2 = new GraphLA("A", "B", "C", "D", "E", "F", "G", "H");
//        g2.addAristasBI("A", "B|1", "C|13", "D|6", "F|5");
//        g2.addAristasBI("B", "C|5", "D|14", "E|3");
//        g2.addAristasBI("C", "E|4", "H|15");
//        g2.addAristasBI("D", "F|7", "G|9");
//        g2.addAristasBI("E", "G|11", "H|8");
//        g2.addAristasBI("F", "G|2", "H|16");
//        g2.addAristasBI("G", "H|10");
//
//        g2.marcarAristasBI("A", "B");
//        g2.marcarAristasBI("A", "D");
//        g2.marcarAristasBI("B", "E");
//        g2.marcarAristasBI("E", "C");
//        g2.marcarAristasBI("A", "F");
//        g2.marcarAristasBI("F", "G");
//        g2.marcarAristasBI("B", "C");
//
//        System.out.println(g2);
//        System.out.println(generaCircuito("A","D"));

        /////////////////////////////////a modo de practicar
//        System.out.println(hayCicloMarcado());

//        g = new GraphLA("A", "B", "C", "D", "E", "F", "G");
//        g.addAristas("A", "B", "C");
//        g.addAristas("B", "D", "E");
//        g.addAristas("C", "F");
//        g.addAristas("E", "G");
//
//        // marcar algunas aristas a mano (dirigidas, un solo objeto cada una)
//        Objects.requireNonNull(getVertice("A")).getAristas().getFirst().setMarcado(true); // A->B
//        Objects.requireNonNull(getVertice("B")).getAristas().get(1).setMarcado(true); // B->E
//        Objects.requireNonNull(getVertice("C")).getAristas().getFirst().setMarcado(true); // C->F
//
//        System.out.println("Antes:");
//        System.out.println(g);
//
//        invertirMarcadosRec();
//        System.out.println("Despues:");
//        System.out.println(g);
//
//        invertirMarcadosRec();
//        System.out.println("Invertido dos veces (igual que el inicio):");
//        System.out.println(g);

//        g = new GraphLA();
//        g= new GraphLA("A", "B", "C", "D", "E", "F", "G", "H");
//
//        g.addAristasPesos("A", "B|8", "C|5", "D|9");
//        g.addAristasPesos("B", "E|9");
//        g.addAristasPesos("C", "B|3", "F|0");
//        g.addAristasPesos("D", "C|6", "G|2");
//        g.addAristasPesos("E", "F|3", "H|4");
//        g.addAristasPesos("F", "H|6");
//        g.addAristasPesos("G", "F|2", "H|9");

//        g.print();
//        System.out.println(g);

        // Como Arista no guarda el origen, lo vamos siguiendo para imprimir
//        List<Arista> camino = g.getShortWay("A", "H");
//        if (camino == null) {
//            System.out.println("No hay camino");
//        } else {
//            String actual = "A";
//            for (Arista a : camino) {
//                String destino = a.getDestino().getValue();
//                System.out.println(actual + " -> " + destino + " | " + a.getPeso());
//                actual = destino;
//            }
//        }

//        System.out.println(prim().getValue());
//        System.out.println(Arrays.toString(new NarioTree[]{getArbolPrim(g.getVertice("A"))}));
//        System.out.println(getArbolPrim(g.getVertice("A")));

//        g = new GraphLA("A", "B", "C", "D");
//        g.addAristas("A", "B", "C");
//        g.addAristas("B", "A");
//        g.addAristas("D", "A", "C", "D");
//        System.out.println(g);
//
//        System.out.println();
//        g.removeVertice("C");
//        System.out.println(g);

//        g = new GraphLA("A", "B", "C", "D");
//        g.addAristasBI("A", "B", "D");
//        g.addAristasBI("B", "D");
//        g.addAristasBI("C", "D");
//        g.addAristas("A", "C");
//        System.out.println(g);

///        //creo q eso ya es algoritmica 1

//        g = new GraphLA("0", "1", "2", "3", "4", "5", "6", "7", "8");
//        g.addAristasBI("0", "1", "2", "3", "5");
//        g.addAristasBI("2","3", "4");
//        g.addAristasBI("3", "4");
//        g.addAristasBI("4", "5");
//        g.addAristasBI("6", "7");
//        g.dfs();
//        System.out.println(g);
//        g.dfs();

//        g = new GraphLA("0", "1", "2", "3", "4");
//        g.addAristas("0", "4", "1", "3");
//        g.addAristas("1", "4");
//        g.addAristas("2", "0");
//        g.addAristas("3", "0", "2", "3");
//        g.addAristas("4", "3");
//        System.out.println(g.hayCircuitoCompleto());
//        System.out.println(g);

//        g = new GraphLA("0", "1", "2", "3", "4", "5", "6");
//        g.addAristas("0", "1", "3", "5");
//        g.addAristas("3", "2", "4");
//        g.addAristas("4", "4", "5");
//        g.addAristas("4", "6");
//        g.addAristas("6", "4", "5");
//        System.out.println(g.countCaminoMasLargo("0", "5"));
//        System.out.println(g);

//        g = new GraphLA("A", "B", "C", "D", "E", "F", "G", "H");
//        g.addAristasBI("A", "B|3", "C|1");
//        g.addAristasBI("B", "D|1", "G|5");
//        g.addAristasBI("C", "D|2", "F|5");
//        g.addAristasBI("D", "E|4", "F|2");
//        g.addAristasBI("E", "G|2", "H|1");
//        g.addAristasBI("F", "H|3");
//        //System.out.println(g);
//
//        g.dijktra("A");
//        System.out.println(g.getVertice("H").getValuesDijkstra());
//        System.out.println(g.getVertice("F").getValuesDijkstra());
//        System.out.println();
//        System.out.println(g);

    }

}
