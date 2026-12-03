package com.bo.upb.algoritmica.graph.la;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * GraphLA
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class GraphLAalgo1 {

    private List<Vertice> vertices;
    public GraphLAalgo1(){
        vertices=new ArrayList<>();

        // vertices                     Lista de vertices
        // vertices.get(0)              Vertice en la posicion 0
        // vertices.get(0).getValue()       String valor del vertice
        // vertices.get(0).getAristas()             Lista de Aristas
        // vertices.get(0).getAristas().get(0)      Arista
        //Arista arista = vertices.get(0).getAristas().get(0);
        // arista.getDestino()          Vertice destino

        // iterando vertices
//        for (Vertice actual : vertices) {
//            System.out.println(actual.getValue());
//        }
//
//        // iterando aristas de un solo vertice
//        //Vertice vertice = vertices.get(0);
//        for (Arista aristas : vertices.get(0).getAristas()) {
//
//        }
//
//        // iterando todas las aristas
//        for (Vertice vertice : vertices) {
//            for (Arista arista : vertice.getAristas()) {
//                System.out.println(arista.getDestino().getValue());
//            }
////        }
    }

    public void addVertices(String...vertices){
        for(String value:vertices){
            this.vertices.add(new Vertice(value));
        }
    }

    public boolean existeVertice(String value){
        for(Vertice vertice:vertices){
            if(vertice.getValue().equals(value)){
                return true;
            }
        }
        return false;
    }

    public Vertice getVertice(String value){
        for(Vertice vertice:vertices){
            if(vertice.getValue().equals(value)){
                return vertice;
            }
        }
        return null;
    }

    public void addAristas(String valueOrigen, String...destinosPesos){
        Vertice origen=getVertice(valueOrigen);
        if(origen==null) return;
        for (String valueDestino : destinosPesos) {
            Vertice destino=getVertice(valueDestino);
            if(destino==null) continue;
            origen.getAristas().add(new Arista(destino,null));//una lista de arista
        }
    }

    // añadir aristas BIdireccionales
    public void addAristasBI(String valueOrigen, String ...destinosPesos) {
        Vertice origen = getVertice(valueOrigen);
        if (origen == null) return;

        for (String valueDestino : destinosPesos) {
            Vertice destino = getVertice(valueDestino);
            if (destino == null) continue;

            boolean existe = origen.getAristas().stream()
                    .anyMatch(A -> A.getDestino() == destino);
            if (!existe)
                origen.getAristas().add(new Arista(destino, null));

            existe = destino.getAristas().stream()
                    .anyMatch(A -> A.getDestino() == origen);
            if (!existe)
                destino.getAristas().add(new Arista(origen, null));
        }
    }

    public void print1() {
        for (Vertice vertice : vertices) {
            String line = (vertice.isMarcado() ? "." : " ")
                    + "[" + vertice.getValue() + "]";
            for (Arista arista : vertice.getAristas()) {
                line += " -> " + arista.getDestino().getValue();
            }
            System.out.println(line);
        }
    }

/// A quien soy adyacente
    public List<String> aqsa(String value){
        List<String> arreglos= new ArrayList<>();
//        Vertice vertice= getVertice(value);
        for (Vertice actual : vertices) {
            for (Arista arista : actual.getAristas()) {
                if (arista.getDestino().getValue().equals(value)) {
                    arreglos.add(actual.getValue());
                }
            }
        }
        return arreglos;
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
    
    public int cantidadAristas(){
        int cantidad= 0;
        for (Vertice vertice : vertices) {
            for (Arista arista : vertice.getAristas()) {
                cantidad++;
            }
        }
        return cantidad;
    }
////yo lo hice con mis manitas pero hay una forma mas facil de hacer esta vaina
//    public boolean hayArista(String verticeOrigen, String verticeDestino) {
//        for (Vertice actual : vertices) {
//            for (Arista arista : actual.getAristas()) {
//                String ver= actual.getValue();
//                if (ver.equals(verticeOrigen)){
//                    if (arista.getDestino().getValue().equals(verticeDestino))
//                        return true;
//                }
//            }
//        }
//        return false;
//    }
    public boolean hayArista(String verticeOrigen, String verticeDestino) {
        Vertice origen = getVertice(verticeOrigen);
        if (origen == null) return false;

        for (Arista arista : origen.getAristas()) {
            if (arista.getDestino().getValue().equals(verticeDestino))
                return true;
        }
        return false;
    }

    public void eliminarArista1(String verticeOrigen, String verticeDestino) {
        Vertice origen= getVertice(verticeOrigen);
        Vertice destino= getVertice(verticeDestino);
        Arista eliminar=null;
        for (Arista arista : origen.getAristas()) {
            if (arista.getDestino().getValue().equals(verticeDestino))
                eliminar= arista;
        }
        if (eliminar != null)
            origen.getAristas().remove(eliminar);
    }

    public void eliminarAristasConVDestino1(String verticeDestino) {

        Arista aEliminar = null;
        for (Vertice actual : vertices) {
            for (Arista arista : actual.getAristas()) {
                if (arista.getDestino().getValue().equals(verticeDestino))
                    aEliminar= arista;
            }
            if (aEliminar != null)
                actual.getAristas().remove(aEliminar);
        }
    }
    /// oootra forma de hacer (la de clase)
//   public void eliminarAristasConVDestino(String valueDestino) {
//        for (Vertice vertice : vertices) {
//            //String line = "";
//            for (int i = vertice.getAristas().size() - 1; i > -1 ; i--) {
//            //for (int i = 0; i < vertice.getAristas().size(); i++) {
//                Arista arista = vertice.getAristas().get(i);
//                //line += arista.getDestino().getValue() + ", ";
//                if (arista.getDestino().getValue().equals(valueDestino)) {
//                    vertice.getAristas().remove(i);
//                    //i--;
//                }
//            }
//            //System.out.println(line);
//        }
//    }

    public void eliminarAristasConVDestino(String valueDestino) {
        for (Vertice vertice : vertices) {
            //String line = "";
            for (int i = vertice.getAristas().size() - 1; i > -1 ; i--) {
                //for (int i = 0; i < vertice.getAristas().size(); i++) {
                Arista arista = vertice.getAristas().get(i);
                //line += arista.getDestino().getValue() + ", ";
                if (arista.getDestino().getValue().equals(valueDestino)) {
                    vertice.getAristas().remove(i);
                    //i--;
                }
            }
            //System.out.println(line);
        }
    }

    public void eliminarVertice(String valueVertice) {
        eliminarAristasConVDestino(valueVertice);
        for (int i = 0; i < vertices.size(); i++) {
            if (vertices.get(i).getValue().equals(valueVertice)) {
                vertices.remove(i);
                return;
            }
        }
    }

    //pos no mas
    public int cantidadAristasDeVertice(String value){
        int i=0;
        Vertice vertice=getVertice(value);
        for (Arista arista : vertice.getAristas()) {
            if (!arista.getDestino().getValue().isEmpty())
                i++;
        }
        return i;
    }


    //devolver los vertices que no esten conectados con nadie asi auu lobo solitario
    public List<Vertice> getVerticesSolitarios() {
        List<Vertice> solitarios = new ArrayList<>();
        for (Vertice vertice : vertices) {
            for (Arista arista : vertice.getAristas()) {
                if (aqsa(arista.getDestino().getValue()).isEmpty() && vertice.getAristas().isEmpty())
                    solitarios.add(vertice);
            }
        }
        return solitarios;
    }

    //si A flecha C y C flecha A= no dirigido
//    dirigido= A flecha C y NO hay C flecha A
    public boolean esGrafoNoDirigido(){
//        Vertice vertice= getVertice(value);
//        Vertice origen= getVertice();
//        Vertice destino= getVertice(actual.getValue());
        for (Vertice actual : vertices) {
            for (Arista arista : actual.getAristas()) {
                if (!hayArista( arista.getDestino().getValue(), actual.getValue()))
                    return false;
            }
        }
       return true;
    }


    /// RECORRIDOS DFS
    public void desmarcarVertices(){
        for (Vertice actual : vertices) {
            actual.setMarcado(false);
        }
    }

    public boolean estanTodosMarcados(){
        for (Vertice v : vertices) {
            if(!v.isMarcado()){
                return false;
            }
        }
        return true;
//        return vertices.stream().allMatch(v -> v.isMarcado() )
    }

    public boolean hayCamino(String valueV1, String valueV2){
        desmarcarVertices();
        Vertice origen= getVertice(valueV1);
        Vertice destino= getVertice(valueV2);
        for (Arista arista : origen.getAristas()) {
            if (arista.getDestino().equals(destino))
                destino.setMarcado(true);
        }
        return false;
    }

    public boolean esEstrella() {
        int count=0;
//        while (cantidadAristas()== vertices.size()){
            for (Vertice vertex : vertices) {
                Vertice centro= getVertice(vertex.getValue());

                if (centro.getAristas().size() == vertices.size() -1) {
                    count++;
                    if (count != 1)
                        return false;
//                    continue;
//                    if (cantidadAristas()==vertices.size()-1)
//                        return true;
                } else if (vertex.getAristas().size()==1) {
                    continue;
                } else {
//                    if (centro.getAristas().size() != vertices.size() -1 || cantidadAristas()==vertices.size()-1)
                        return false;
                }
            }
//        }
        return true;
    }

    public boolean hayCiclo() {
        desmarcarVertices();
        for (Vertice vertex : vertices) {
            for (Arista arista : vertex.getAristas()) {
                dfs(vertex);
                vertex.setMarcado(true);
                if (arista.getDestino().isMarcado())
                    return true;
            }
        }
        return false;
    }

    public boolean estanTodosConectados(){
        desmarcarVertices();
        dfsES(vertices.get(0));
        return estanTodosMarcados();
    }

    public void dfs(){
        if (vertices.isEmpty()) return;
//        vertices.get(0); //agarra el primer caracter del grafo
        for (Vertice v : vertices) {
            if (!v.isMarcado())
                dfs(v); //con esto ya llama A todos
        }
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

    public boolean hayCircuitoCompleto() {
        desmarcarVertices();
        Vertice vInicial = vertices.get(0);
        return dfsCircuitoCompleto(vInicial, vInicial, 1);
        //return dfsCircuitoCompleto(vertices.get(0), vertices.get(0), 1);
    }

    public boolean dfsCircuitoCompleto(Vertice v, Vertice vInicial, int count) {
        v.setMarcado(true);
        System.out.println("visitado: " + v.getValue() + " count = " + count);
        for (Arista arista : v.getAristas()) {
            if (arista.getDestino() == vInicial) {
                System.out.println("countxxx = " + count);
                //return estanTodosMarcados(); // luciana
                if (count == vertices.size())
                    return true;
            }
            if (!arista.getDestino().isMarcado()) {
                boolean result = dfsCircuitoCompleto(arista.getDestino(), vInicial, count + 1);
                arista.getDestino().setMarcado(false);
                if (result) // parraga
                    return true;
            }
        }
        return false;
    }

    /** TAREITA PARA LA CASA UWUWUWUWUW
     * Método que elimina las aristas bucles
     * Las aristas bucles son aquellas que salen de un vertice y vuelven al mismo vertice
     */
    // Retorna true si existe algún bucle en el grafo
    public boolean hayBucles() {
        for (Vertice vertex : vertices) {
            for (Arista arista : vertex.getAristas()) {
                if (arista.getDestino().getValue().equals(vertex.getValue()))
                    return true;
            }
        }
        return false;
    }

    public int cantidadVerticesConEntradas() {
        int count=0;
        for (Vertice vertex : vertices) {
            if (!aqsa(vertex.getValue()).isEmpty())
                count++;
        }
        return count;
    }

    public int cantidadIslas() {
        desmarcarVertices();
        int count = 0;
        for (Vertice vertex : vertices) {
            if (!vertex.isMarcado()) {
                dfs(vertex);
                count++;
            }
        }
        return count;
    }

    public void unirIslas() {
        desmarcarVertices();
        if (cantidadIslas()==0) return;
        desmarcarVertices();
        Vertice aux=null;
        for (Vertice vertex : vertices) {
            if (!vertex.isMarcado()) {
                if (aux!= null)
                    aux.getAristas().add(new Arista(vertex,null));
                dfs(vertex);
                aux= vertex;
            }
        }
        desmarcarVertices();
    }


    public void invertirAristas1(){
        List<Vertice> origenes = new ArrayList<>();
        List<Vertice> destinos = new ArrayList<>();
//        Vertice aux=null;
        for (Vertice vertice : vertices) {
            for (Arista arista : vertice.getAristas()) {
                origenes.add(vertice);      // de dónde sale
                destinos.add(arista.getDestino());
//                eliminarAristasConVDestino1(arista.getDestino().getValue());
            }
        }
        for (Vertice vertice : vertices) {
            eliminarAristasConVDestino1(vertice.getValue());
        }
        for (int i = 0; i < origenes.size(); i++) {
            destinos.get(i).getAristas().add(new Arista(origenes.get(i), null));
        }
    }

//    public void eliminarAristasConVDestino(String valueDestino) {
//        for (Vertice vertice : vertices) {
//            //String line = "";
//            for (int i = vertice.getAristas().size() - 1; i > -1 ; i--) {
//                //for (int i = 0; i < vertice.getAristas().size(); i++) {
//                Arista arista = vertice.getAristas().get(i);
//                //line += arista.getDestino().getValue() + ", ";
//                if (arista.getDestino().getValue().equals(valueDestino)) {
//                    vertice.getAristas().remove(i);
//                    //i--;
//                }
//            }
//            //System.out.println(line);
//        }
//    }

//    public void eliminarAristasConVDestino1(String verticeDestino) {
//
//        Arista aEliminar = null;
//        for (Vertice actual : vertices) {
//            for (Arista arista : actual.getAristas()) {
//                if (arista.getDestino().getValue().equals(verticeDestino))
//                    aEliminar= arista;
//            }
//            if (aEliminar != null)
//                actual.getAristas().remove(aEliminar);
//        }
//    }

    public void eliminarAristasConVDestino2(String valueDestino) {
        for (Vertice vertice : vertices) {
            //String line = "";
            for (int i = vertice.getAristas().size() - 1; i > -1 ; i--) {
                //for (int i = 0; i < vertice.getAristas().size(); i++) {
                Arista arista = vertice.getAristas().get(i);
                //line += arista.getDestino().getValue() + ", ";
                if (arista.getDestino().getValue().equals(valueDestino)) {
                    vertice.getAristas().remove(i);
                    //i--;
                }
            }
            //System.out.println(line);
        }
    }

    public void eliminarBucles() {
        for (Vertice actual : vertices) {
            Arista aEliminar = null;
            for (Arista arista : actual.getAristas()) {
                if (arista.getDestino().getValue().equals(actual.getValue()))
                    aEliminar = arista;
            }
            if (aEliminar != null)
                actual.getAristas().remove(aEliminar);
        }
    }
    /**
     * Funcion que retorna la cantidad de aristas bidireccionales
     * @return
     */
    public int cantidadAristasBidireccionales() {
        int i =0;
        for (Vertice vertice : vertices) {
            for (Arista arista : vertice.getAristas()) {
                if (hayArista(arista.getDestino().getValue(),vertice.getValue()))
                    i++;
            }
        }
        return i;
    }

    public int caminoMasLargo(String valueA, String valueB){
        Vertice u= getVertice(valueA);
        Vertice v= getVertice(valueB);
//        int camino= caminoMasLargo(u,v);
//        return camino==0? 0: camino-1;
        return 0;
    }

    //dado un vertice quiero al camino mas largo para llegar A otro vertice
    public int caminoMasLargo(Vertice actual, Vertice destino){
        actual.setMarcado(true);
        int count=0;
        if (actual==destino) return 1;
        for (Arista arista : actual.getAristas()) {

            int countchild= caminoMasLargo(actual,destino);

        }
        return count;
    }

//    private Vertice getVerticeMenorPesoAcumulado() {
//        Vertice vmin = null;
//        for (Vertice v : vertices) {
//            if (!v.isMarcado() && v.getDijksPesoAcumulado() != null) {
//                if (vmin == null || v.getDijksPesoAcumulado() < vmin.getDijksPesoAcumulado())
//                    vmin = v;
//            }
//        }
//        return vmin;
//    }
//
//    public void dijkstra(String valueOrigen) {
//        Vertice v = getVertice(valueOrigen);
//        if (v == null) return;
//        v.setDataDijkstra(0d, null, 0);
//        while (v != null) {
//            for (Arista arista : v.getAristas()) {
//                if (arista.getDestino().isMarcado())
//                    continue;
//                Double newPa = v.getDijksPesoAcumulado() + arista.getPeso();
//                if (arista.getDestino().getDijksPesoAcumulado() == null
//                        || newPa < arista.getDestino().getDijksPesoAcumulado()) {
//                    arista.getDestino().setDataDijkstra(newPa, v, v.getLongitud() + 1);
//                }
//            }
//            v.setMarcado(true);
//            v = getVerticeMenorPesoAcumulado();
//        }
//    }
//
//    private void printValoresDijkstra() {
//        for (Vertice v : vertices) {
//            Vertice ant = v.getDijksAntecesor();
//            System.out.printf("{%s}: %s, %s, %s", v.getValue()
//                    , v.getDijksPesoAcumulado(), (ant == null ? "-" : ant.getValue())
//                    , v.getLongitud());
//            System.out.println();
//        }
//    }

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

    //["B|5"]
    public void addAristasBIPesos(String valueOrigen, String ...destinosPesos) {
        Vertice origen = getVertice(valueOrigen);
        if (origen == null) return;

        for (String destinoPeso : destinosPesos) {
            String[] array= destinoPeso.split(Pattern.quote("|"));
            Vertice destino = getVertice(array[0]);
            if (destino == null) continue;

            boolean existe = origen.getAristas().stream()
                    .anyMatch(A -> A.getDestino() == destino);
            if (!existe)
                origen.getAristas().add(new Arista(destino, Double.parseDouble(array[1])));

            existe = destino.getAristas().stream()
                    .anyMatch(A -> A.getDestino() == origen);
            if (!existe)
                destino.getAristas().add(new Arista(origen, Double.parseDouble(array[1])));
        }
    }

    public int contarHojas(Vertice v) {
        // una hoja es un vértice sin aristas salientes
        int count=0;
        for (Vertice vertex : vertices) {
            for (Arista arista : vertex.getAristas()) {
                if (arista.getDestino().getValue().isEmpty())
                    count+= contarHojas(vertex);;
            }
        }
        return count;
    }

    public int contarVerticesMarcados(Vertice v) {
        // contar cuántos vértices tienen marcado = true
        // usando recursividad y dfs
//        v.setMarcado(true);
        int count = v.isMarcado()? 1:0;

        for (Arista arista : v.getAristas()) {
//            dfs(v);
            if (v.isMarcado())
                count= count+ contarVerticesMarcados(arista.getDestino());
        }

        return count;
    }

    public boolean hayCamino(Vertice actual, Vertice destino) {
        actual.setMarcado(true);
        if (actual== destino) return true;
        for (Arista arista : actual.getAristas()) {
            if (!arista.getDestino().isMarcado()) {
                boolean camino=hayCamino(arista.getDestino(), destino);
                if (camino) return true;
            }
        }
        return false;
    }

    public boolean hayCamino(String origen, String destino, String intermedio) {
        Vertice primero = getVertice(origen);
        Vertice medio = getVertice(intermedio);
        Vertice ultimo = getVertice(destino);

        desmarcarVertices();
        boolean aux1 = hayCamino(primero, medio);
        desmarcarVertices();
        boolean aux2 = hayCamino(medio, ultimo);

        return aux1 && aux2;
    }

    public void invertirArista1() {
        List<String[]> invertidas = new ArrayList<>();
        for (Vertice origen : vertices) {
            for (Arista arista : origen.getAristas()) {
                invertidas.add(new String[]{
                        arista.getDestino().getValue(),
                        origen.getValue()
                });
            }
        }
        for (Vertice v : vertices) {
            v.getAristas().clear();
        }
        for (String[] par : invertidas) {
            addAristas(par[0], par[1]);
        }
    }
        public static void main(String[] args) {
            GraphLAalgo1 g= new GraphLAalgo1();
//            g.addVertices("A","B","C","D","E");
//            g.addAristas("A","B","C");
//            g.addAristas("B","A");
//            g.addAristas("C","A");
//            g.addAristas("D","A","C","D");
//            g.print();
//            System.out.println();

//        g.addVertices("A","B","C","D","e");
//        g.addAristasBI("A","B","C");
//        g.addAristasBI("B","A","D");
//        g.addAristasBI("C","D");
//        g.addAristasBI("D","e");
//        g.addAristas("C","C"); ///-> bucle
//        g.print();

//        g.addVertices("0","1","2","3","4","5","6");
//        g.addAristasBI("0","1","2","3");
//        g.addAristasBI("2","3");
//        g.addAristasBI("4","6");
//        g.print();
//        System.out.println();
//        g.dfs();
//        g.print();

//        g.addVertices("0", "1", "2", "3", "4", "5", "6");
//        g.addAristas("0", "1", "3");
//        g.addAristas("3", "2", "4");
//        g.addAristas("4", "6");
//        g.addAristas("6", "4", "5");

//        g.addVertices("0", "1", "2", "3", "4", "5", "6");
//        g.addAristas("0", "3");
//        g.addAristas("1", "0");
//        g.addAristas("3", "2");
//        g.addAristas("4", "3", "6");
//        g.addAristas("6", "4", "5");
//        g.print();
//        System.out.println(g.estanTodosConectados());
//        // true

//        g.addVertices("0", "1", "2", "3", "4", "5", "6");
//        g.addAristas("0", "3");
//        g.addAristas("1", "0");
//        g.addAristas("3", "2");
//        g.addAristas("4", "6");
//        g.addAristas("6", "4");
//        System.out.println(g.estanTodosConectados());
            // false
//        g.print();
//        g.addVertices("0", "1", "2", "3","4");
//        g.addAristas("0","1","3");
//        g.addAristas("1","4");
//        g.addAristas("2","0");
//        g.addAristas("3","0","3");
//        g.addAristas("4","3");
//        g.print();

//            g.addVertices("A", "B", "C", "D","E", "F", "G");
//            g.addAristasBIPesos("A", "B|3", "C|2", "D|4");
//            g.addAristasBIPesos("B", "C|1", "E|8");
//            g.addAristasBIPesos("C", "D|2", "E|3", "F|5");
//            g.addAristasBIPesos("D", "F|2");
//            g.addAristasBIPesos("E", "F|3", "G|1");
//            g.addAristasBIPesos("F", "G|6");
//            g.print();
//            g.dijkstra("A");

//            System.out.println(g.cantidadAristas());
//            System.out.println("A quien soy arista: "+g.aqsa("A"));
//        System.out.println("Es arista si o no: "+g.hayArista("D","A"));
//            g.eliminarArista1("A","B");
//        g.eliminarAristasConVDestino("C");
//            g.print();
//            System.out.println("Cantidad de aristas: "+g.cantidadAristasDeVertice("C"));
//            System.out.println("Vertices solitarios: "+ g.getVerticesSolitarios());
//            System.out.println("Grafo no dirigido: "+g.esGrafoNoDirigido());
//        System.out.println("Cantidad arsitas BI: "+g.cantidadAristasBidireccionales());
//        g.eliminarBucles();
//        g.print();

//        System.out.println(g.estanTodosConectados());
//        System.out.println("Hay circuito: "+g.hayCircuito("0"));

            //para practicar
//            g.addVertices("A", "B", "C", "D","E");
//            g.addAristasBIPesos("A","B|5","C|3");
//            g.addAristasBIPesos("B","D|2");
//            g.addAristasBIPesos("C","D|4");
//            g.addAristasBIPesos("D","E|1");
//            g.print();

//            g.addVertices("A", "B", "C", "D", "E", "F");
//            g.addAristasBI("A", "B");
//            g.addAristasBI("B", "C");
//            g.addAristasBI("D", "E");
//            g.addAristasBI("F", "F");  // F solo, bucle
//            g.print();
//            System.out.println("Cantidad de islas: " + g.cantidadIslas());
//            System.out.println("Hay bucles si o no: "+g.hayBucles());
//            System.out.println("Cantidad entradas: "+g.cantidadVerticesConEntradas());

            // debería dar true
//            g.addVertices("A", "B", "C", "D");
//            g.addAristasBI("A", "B", "C", "D");

// debería dar false
//            g.addVertices("A", "B", "C", "D");
//            g.addAristasBI("A", "B", "C");
//            g.addAristasBI("B", "C");

//            g.print1();
//            System.out.println(g.esEstrella());
// Caso 2
//            g = new GraphLA();
//            g.addVertices("0", "1", "2", "3", "4", "5", "6");
//            g.addAristasBI("0", "1", "2", "3");
//            g.addAristasBI("2", "3");
//            g.addAristasBI("4", "6");
//            g.print1();

            g.addVertices("A", "B", "C", "D", "E", "F", "G");
            g.addAristasBI("A", "B");
            g.addAristasBI("B", "C");
            g.addAristasBI("D", "E");
            g.addAristasBI("F", "G");
            g.print1();
            System.out.println();
            g.unirIslas();
            g.print1();

//// Caso 3
            g = new GraphLAalgo1();
//            g.addVertices("A", "B", "C", "D");
//            g.addAristas("A", "B", "C");
//            g.addAristas("B", "B", "C");
//            g.addAristas("C", "B");
//            g.addAristas("D", "A");
//            g.print1();
//            System.out.println();
//            g.invertirAristas1();
//            g.print1();

//            g.addVertices("A", "B", "C", "D");
//            g.addAristas("A", "B", "C");
//            g.addAristas("B", "D");
//            g.addAristas("C", "D");
//            System.out.println(g.hayCamino("A", "D", "B")); // true
//            System.out.println(g.hayCamino("A", "D", "C")); // true
//            System.out.println(g.hayCamino("B", "D", "C")); // false ← B no llega a C

        }

    }


