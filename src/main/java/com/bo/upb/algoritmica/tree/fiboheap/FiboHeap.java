package com.bo.upb.algoritmica.tree.fiboheap;

import com.bo.upb.algoritmica.tree.nario.NarioTree;
import com.bo.upb.algoritmica.tree.nario.Node;
import com.bo.upb.algoritmica.tree.print.nario.TNPrintUtil;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * FiboHeap
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class FiboHeap {

    @Getter
    private List<NarioTree> trees = new ArrayList<>();
    @Setter
    private NarioTree min;

    public void insert(int value) {
        NarioTree t = new NarioTree(value);
        t.setDegree(0);
        trees.add(0, t);

        if (min == null || value < min.getRoot().getValue())
            min = t;
    }
    //para estudiar
//    public static FiboHeap createDefaultTest() {
//        FiboHeap f = new FiboHeap();
//
//        NarioTree t8 = new NarioTree(8);
//        t8.putChildren(8, 10, 13);
//        t8.putChildren(10, 14);
//        t8.putChildren(13, 11);
//        t8.setDegree(2);
//        f.getTrees().add(t8);
//        f.setMin(t8);
//
//        NarioTree t20 = new NarioTree(20);
//        t20.putChildren(20, 21);
//        t20.setDegree(1);
//        f.getTrees().add(t20);
//
//        NarioTree t30 = new NarioTree(30);
//        t30.setDegree(0);
//        f.getTrees().add(t30);
//
//        return f;
//    }

//    ///lo de clase
    public static FiboHeap createDefaultTest() {
        FiboHeap f = new FiboHeap();

        NarioTree t;

        t = new NarioTree(15);
        t.setDegree(0);
        f.getTrees().add(t);

        t = new NarioTree(27);
        t.putChildren(27, 35, 88, 42);
        t.putChildren(42, 70, 67);
        t.setDegree(2);
        f.getTrees().add(t);

        t = new NarioTree(33);
        t.putChildren(33, 45);
        t.setDegree(1);
        f.getTrees().add(t);

    //        t = new NarioTree(13);
    //        t.putChildren(13, 22, 46);
    //        t.putChildren(46, 52);
    //        t.setDegree(2);
    //        f.getTrees().add(t);
    //        f.setMin(t);
    //
    //        t = new NarioTree(18);
    //        t.putChildren(18, 76);
    //        t.setDegree(1);
    //        f.getTrees().add(t);
        return f;
    }

    public int extractMin() {
        int valueResult = min.getRoot().getValue();

        // paso de los hijos como nuevos arboles
        for (Node child : min.getRoot().getChildren()) {
            NarioTree t = new NarioTree(child);
            t.setDegree(t.depth(t.getRoot()) - 1);
            trees.add(t);
        }

        trees.remove(min);
        min = null;

        NarioTree[] arrayAux = cleanUp();
        trees.clear();
        trees.addAll(Arrays.stream(arrayAux)
                .filter(t -> t != null).toList());

        // PRACTICA CASA
        // actualizar el puntero min al arbol con el minimo valor en la raiz

        return valueResult;
    }

    private NarioTree[] cleanUp() {
        int maxDegree = trees.stream()
                .mapToInt(NarioTree::getDegree).max().orElse(0);
        NarioTree[] arrayAux = new NarioTree[maxDegree * 3];

        for (NarioTree t : trees) {
            if (arrayAux[t.getDegree()] == null) {
                arrayAux[t.getDegree()] = t;
            } else {
                do {
                    NarioTree t2 = arrayAux[t.getDegree()];
                    t = fusion(t2, t);
                    arrayAux[t.getDegree() - 1] = null;
                } while (arrayAux[t.getDegree()] != null);
                arrayAux[t.getDegree()] = t;
            }
        }
        return arrayAux;
    }

    private NarioTree fusion(NarioTree t1, NarioTree t2) {
        //no se usa set children porque eso reemplaza totalmente a los child
        //moraleja: set reemplaza, get.add añade
        if (t1.getRoot().getValue() < t2.getRoot().getValue()) {
            t1.getRoot().getChildren().add(t2.getRoot());
            t1.setDegree(t1.getDegree() + 1);
            return t1;
        } else {
            t2.getRoot().getChildren().add(t1.getRoot());
            t2.setDegree(t2.getDegree() + 1);
            return t2;
        }
    }

    //a modo de practicar

    public void deleteC(int valor) {
        for (int i = 0; i < trees.size(); i++) {
            NarioTree arbol = trees.get(i);
            Node raiz = arbol.getRoot();

            // Caso 1: el nodo que queremos borrar es una raíz.
            if (raiz.getValue() == valor) {
                trees.remove(i);
                promoverHijos(raiz);

                if (arbol == min) {
                    actualizarMin();
                }
                return;
            }

            // Caso 2: buscamos al padre dentro del árbol.
            Node padre = buscarPadre(raiz, valor);
            if (padre == null) {
                continue;
            }

            for (int j = 0; j < padre.getChildren().size(); j++) {
                Node hijo = padre.getChildren().get(j);

                if (hijo.getValue() == valor) {
                    padre.getChildren().remove(j);
                    arbol.setDegree(raiz.getChildren().size());
                    promoverHijos(hijo);
                    return;
                }
            }
        }
    }

    private Node buscarPadre(Node actual, int valor) {
        for (Node hijo : actual.getChildren()) {
            if (hijo.getValue() == valor) {
                return actual;
            }

            Node padreEncontrado = buscarPadre(hijo, valor);
            if (padreEncontrado != null) {
                return padreEncontrado;
            }
        }

        return null;
    }

    private void promoverHijos(Node nodoBorrado) {
        for (Node hijo : nodoBorrado.getChildren()) {
            NarioTree nuevoArbol = new NarioTree(hijo);
            nuevoArbol.setDegree(hijo.getChildren().size());
            trees.add(nuevoArbol);
        }
    }

    private void actualizarMin() {
        min = null;

        for (NarioTree arbol : trees) {
            if (min == null || arbol.getRoot().getValue() < min.getRoot().getValue()) {
                min = arbol;
            }
        }
    }

    public static int contarNodos(Node nodo) {
        if (nodo == null) {
            return 0;
        }

        int total = 1; // Contamos el nodo actual.

        for (Node hijo : nodo.getChildren()) {
            total += contarNodos(hijo);
        }

        return total;
    }

    public void delete(int nro) {
        for (int i = 0; i < trees.size(); i++) {
            NarioTree t = trees.get(i);
            Node n = t.getRoot();

            if (n.getValue() == nro) {
                for (Node child : n.getChildren())
                    trees.add(new NarioTree(child));
                trees.remove(i);
                break;
            }
            if (deleteNode(n, nro)) {
                t.setSize(contarNodos(n));
                t.setDegree(t.depth(n) - 1);
                break;
            }
        }
        min = null;
        for (NarioTree t : trees) {
            if (min == null || t.getRoot().getValue() < min.getRoot().getValue())
                min = t;
        }
    }
    private boolean deleteNode(Node node, int nro) {
        for (Node child : node.getChildren()) {
            if (child.getValue() == nro) {
                for (Node c : child.getChildren())
                    trees.add(new NarioTree(c));
                node.getChildren().remove(child);
                return true;
            }
            if (deleteNode(child, nro))
                return true;
        }
        return false;
    }

    public boolean estadoValido() {
        if (trees.isEmpty()) {
            return min == null;
        }

        if (min == null) {
            return false;
        }

        boolean minEstaEnBosque = false;
        int claveMin = min.getRoot().getValue();

        for (NarioTree tree : trees) {
            Node raiz = tree.getRoot();

            boolean padreMenor = estadoValidoSolito(raiz);
            if (!padreMenor) {
                return false;
            }

            if (hijosDirecto(raiz) != tree.getDegree()) {
                return false;
            }

            if (raiz.getValue() < claveMin) {
                return false;
            }

            if (tree == min) {
                minEstaEnBosque = true;
            }
        }

        return minEstaEnBosque;
    }

    //para un arbol solito
    public boolean estadoValidoSolito(Node node) {
        for (Node child : node.getChildren()) {
            if (node.getValue() > child.getValue()) {
                return false;
            }

            if (!estadoValidoSolito(child)) {
                return false;
            }
        }
        return true;
    }

    public int hijosDirecto(Node node){
        int contador=0;
        for (Node child : node.getChildren()) {
            if (child != null)
                contador++;
        }
        return contador;
    }

    public static void main(String[] args) {
        FiboHeap f = FiboHeap.createDefaultTest();
        System.out.println();
//        System.out.println("min: " + f.extractMin());
//        for (NarioTree t : f.getTrees()) {
//            TNPrintUtil.print(t.getRoot());
//        }
        //participacion
//        f.delete(42);
//        f.delete(70);

        //f.delete(88);
        //f.delete(33);
        for (NarioTree tree : f.getTrees()) {
            TNPrintUtil.print(tree.getRoot());
            System.out.println();
        }
        System.out.println("¿Estado válido? " + f.estadoValido());
//        FiboHeap f = new FiboHeap();
//        for (int i = 1; i < 11 ; i++) {
//            f.insert(i * 10);
//        }
//        System.out.println();
    }
}
