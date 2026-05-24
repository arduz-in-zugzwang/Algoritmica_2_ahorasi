package com.bo.upb.algoritmica.tree.nario;

import com.bo.upb.algoritmica.tree.nario.print.TNPrint;
import com.bo.upb.algoritmica.tree.nario.print.TNPrintUtil;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

public class NarioTree implements TNPrint {
    @Getter
    @Setter
    private Node root;

    @Getter
    private int size;
    //constructor
    public NarioTree (int value) {
        root = new Node(value);
        size = 1;
    }

    public Node getNode(int valueToSearch, Node node) {
        if (node == null)
            return null;

        if (node.getValue() == valueToSearch)
            return node;

        for (Node child :node.getChildren()) {
            Node aux =getNode (valueToSearch, child); ///puntero, ahorita estamos cortando busqueda
            if (aux != null)
                return aux;
        }
        return null;

    }

    public int getsizeRecursivo(Node node){
        int contador=0;
//        int aux=0;
        for (Node child : node.getChildren()) {
//
            contador = contador+ getsizeRecursivo(child);
//            getsizeRecursivo(child);
        }
        return contador +1 ;
    }

    public int suma(Node node){
        int contador= node.getValue();
        for (Node child : node.getChildren()) {
//            System.out.println("Prueba");
            int aux= suma(child);
            contador = contador+ aux;
//            getsizeRecursivo(child);
        }
        return contador ;
    }

    public int maximo(Node node){
//        Integer max= Integer.MIN_VALUE;
        int max= node.getValue();
//        if (node==null) return max;
        if (node.isLeaf()) return node.getValue();

        for (Node child : node.getChildren()) {
//            if (max< node.getChildren().getLast().getValue()){}
            int aux= maximo(child);
            if (aux > max)
                max= aux;
        }
        return max;
    }

    public int minimo(Node node){
        int min= node.getValue();
        if (node.isLeaf()) return node.getValue();

        for (Node child : node.getChildren()) {
//            if (max< node.getChildren().getLast().getValue()){}
            int aux= minimo(child);
            if (aux < min)
                min= aux;
        }

        return min;
    }

    public void putChildren(int valueParent, Integer...children) {
        Node parent = getNode (valueParent, root);
        if (parent == null)
            return;

        for (Integer valueChild :children) {
            parent.getChildren().add(new Node (valueChild));
            size++;
        }
    }

    public boolean isBinary(Node node){
        int i=0;
        if (node.isLeaf()) return true;
        boolean aux2= true;
        for ( Node child: node.getChildren()) {
            i++;
            aux2= aux2 && isBinary(child);
//            System.out.print(i+" ");
//            System.out.println(aux2);
        }
        if (i== 1 || i==2 || i==0){
            return aux2;
        }else{ return false;}

    }

    public boolean isLineal(Node node){
        int i=0;
        if (node.isLeaf()) return true;
        boolean aux2= true;
        for ( Node child: node.getChildren()) {
            i++;
            aux2= aux2 && isBinary(child);
//            System.out.print(i+" ");
//            System.out.println(aux2);
        }
        if (i== 1 || i==0){
            return aux2;
        }else{ return false;}

    }

    public int gradoArbol(Node node) {
        if (node.isLeaf()) return 0;
        int i = 0;
//        int max=0;
        for (Node child : node.getChildren()) {
            int max= gradoArbol(child);
            if (i< max) {
                i=max;
            }
        }
        int tama= node.getChildren().size();
        if (i<tama)
            i=tama;
//        max=i;

        return i;
    }

    public int cantidadNodosPadres(Node node){
        int i=0;
        if (node.isLeaf()) return 0;

        for (Node child : node.getChildren()) {
            int aux= cantidadNodosPadres(child);
            if (!child.isLeaf())
                i+= aux;
//            if (child.isLeaf())
//                return 0;
        }
        return i+1;
    }

    /// ESQUELETO INT
    public int funcionRec(Node node) {
        if (node == null)
            return 0;
        if (node.isLeaf())
            return 1;

        int result = 0;
        for (Node child : node.getChildren()) {
            int resultChild = funcionRec(child);
            result += resultChild;
        }
        return result + 1;
    }

    public void print(Node node) {

        System.out.println(node);
        for (Node child : node.getChildren()) {
            print(child);
        }
    }

    public boolean areSiblings(Node node, int value1, int value2) {
        if (node == null)
            return false;

        System.out.println(node);
        if (node.isLeaf())
            return false;

        boolean existValue1 = false;
        boolean existValue2 = false;
        for (Node child : node.getChildren()) {
            if (child.getValue() == value1)
                existValue1 = true;
            if (child.getValue() == value2)
                existValue2 = true;
        }
        if (existValue1 && existValue2)
            return true;

        for (Node child : node.getChildren()) {
            boolean childResult = areSiblings(child, value1, value2);
            if (childResult)
                return true;
        }
        return false;
    }

    public void removeLeaves(Node node){

        ArrayList<Node> nuevo= new ArrayList<>(size);
//        nuevo.addAll(node.getChildren());
        for (Node child : node.getChildren()) {
            if (child.isLeaf()) {
                nuevo.add(child);
            } else {
                removeLeaves(child);
            }
        }
//        System.out.println(nuevo);
        node.getChildren().removeAll(nuevo);
    }

    public void deleteLeaves(Node node){
        if (node==null) return;

        ArrayList<Node> remover= new ArrayList<>(getsizeRecursivo(root));
        for (Node child : node.getChildren()) {
//            deleteLeaves(child);
            if (child.isLeaf()){
                remover.add(child);
            } else {
                deleteLeaves(child);
            }
        }
        node.getChildren().removeAll(remover);

//        size--;
    }

    public ArrayList<Integer> nivelEsperado(Node node, int nivel){
        ArrayList<Integer> resultado= new ArrayList<>();

        if (nivel == 0) {
            resultado.add(node.getValue());
        } else {
            for (Node child : node.getChildren()) {
                resultado.addAll(nivelEsperado(child, nivel - 1));
            }
        }
        return resultado;
    }

    public List<Integer> ancestros(int valueToSearch, Node node){
//        Node node= root;
        List<Integer> padres= new ArrayList<>();
        int i=0;
        //ya recorri pero quiero los otros padres hasta llegar a la raiz
        //tengo que ver en los casos cuando !valueToSearch
        for (Node child : node.getChildren()) {
            if (child.getValue()==valueToSearch) {
                padres.add(node.getValue());
//                if (padres.addAll(ancestros(child, valueToSearch))){

//                    padres.add(node.getValue());
////                padres.addAll(ancestros(child, valueToSearch));

//                }
            } else {
                List<Integer> resultado = ancestros(valueToSearch, child);
                if (!resultado.isEmpty()) {
                    padres.addAll(resultado);
                    padres.add(node.getValue());
                }
            }


        }

//        System.out.print(padres);
        return padres;
    }

    public boolean gemelos(Node node,int x){
        int i=0;
        for (Node child : node.getChildren()) {
            if (child.getValue()==x){
                i++;
                if (i==2)
                    return true;
            }
            if (gemelos(child, x)) return true;
        }
        return false;
    }

    /// para practicar asi bien
    public boolean exists(Node node, int x){
        for (Node child : node.getChildren()) {
            if (child.getValue()== x)
                return true;
            if (exists(child,x)) return true;
        }
        return false;
    }

    public int cantidadNivelesPares(Node node, int nivel){
        if (node== null) return 0;
//        if (node.isLeaf())return 1;
        int i=0;

        for (Node child : node.getChildren()) {
            i+= cantidadNivelesPares(child, nivel +1);

        }
        if (nivel %2==0) {
            i++;
        }
        return i;
    }

    public boolean esLineal(Node node){
//        int i=0;
//        boolean flag=true;
        if (node == null) return true;
        if (node.getChildren().size() > 1) return false;
        for (Node child : node.getChildren()) {
            if (!esLineal(child)) return false;
        }
        return true;
    }

    public List<Integer> camino(Node node, int x){
        List<Integer> nuevo= new ArrayList<>();
//        nuevo.add(root.getValue());
        for (Node child : node.getChildren()) {
            if (x== child.getValue()) {
                nuevo.add(node.getValue());
                    nuevo.add(x);
            } else {
                List<Integer> aux= camino(child, x);
                if (!aux.isEmpty()) {
                    nuevo.add(node.getValue());
                    nuevo.addAll(aux);
                }
            }
        }
        return nuevo;
    }

    public static void main() {
        NarioTree t;
//        t= new NarioTree(5);
//        t.putChildren(5,10,20,30);
//        t.putChildren(10,12);
//        t.putChildren(30,33,39);
//        t.putChildren(39,0);
//        t.print(t.getRoot());

//        t= new NarioTree(1);
//        t.putChildren(1,10,20);
//        t.putChildren(10,11,14);
//        t.putChildren(14,33,39);
//        t.putChildren(39,0);

///        el feo
//        t= new NarioTree(1);
//        t.putChildren(1,10,20);
//        t.putChildren(10,11,14);
//        t.putChildren(14,33,39);
//        t.putChildren(39,0,4,5,2,567,4);

        /// ARBOL LINEAL
//        t= new NarioTree(1);
//        t.putChildren(1,10);
//        t.putChildren(10,11);
//        t.putChildren(11,9);
//        t.putChildren(39,);

        ///gemelos
//        t = new NarioTree(1);
//        t.putChildren(1, 10);
//        t.putChildren(10, 5,6);  // 5 y 5 son gemelos
////        t.putChildren(20, 3, 7);
//        t.putChildren(5,67);

        t = new NarioTree(1);
        t.putChildren(1, 10, 20);
        t.putChildren(10, 14);
        t.putChildren(14, 39);

        TNPrintUtil.print(t);
        System.out.println("Hoal "+t.camino(t.root, 39) );
//        System.out.println("Los caminos de la vida: "+t.camino(t.root, 5));
        //lo que estoy usando para practicar
//        System.out.println("Existes si o no: "+t.exists(t.root,20));
//        System.out.println("Cantidad de niveles pares: "+t.cantidadNivelesPares(t.root, 0));
//        System.out.println("Es lineal: "+t.isLineal(t.root));
//        System.out.println("Hojas eliminadas: ");
//        t.deleteLeaves(t.root);
//        t.removeLeaves(t.root);
//        TNPrintUtil.print(t);

//        System.out.println("Es binario si o no: "+t.isBinary(t.root) );
//        System.out.println("Get size recursivo: "+t.getsizeRecursivo(t.root));
//        System.out.println("Suma: "+t.suma(t.root));
//        System.out.println("Valor maximo: "+t.maximo(t.root));
//        System.out.println("Valor mínimo: "+t.minimo(t.root));
//        System.out.println("Grado del arbol: "+t.gradoArbol(t.root));
//        System.out.println("Cabtidad nodos padres: "+t.cantidadNodosPadres(t.root));
//        System.out.println("Es lineal: "+t.isLineal(t.root));
//        System.out.println("Son hermanos "+t.areSiblings(t.root,33,39));
//        System.out.println("Nivel esperado y sus valores:"+t.nivelEsperado(t.root,3));
//        System.out.println("Ancestros: "+t.ancestros(3,t.root));
//        System.out.println("Gemelos si o no: "+t.gemelos(t.root,5));
//        System.out.println(t.getSize());
    }

}
