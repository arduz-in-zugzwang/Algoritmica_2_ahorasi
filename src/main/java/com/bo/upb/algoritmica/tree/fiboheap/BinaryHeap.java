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
public class BinaryHeap {

    @Getter
    private List<NarioTree> trees = new ArrayList<>();
    @Setter
    private NarioTree min;

    public void insert(int value) {
        NarioTree t = new NarioTree(value);
        t.setDegree(0);
        trees.add(0, t);

        //realizar logica correspondiente
        //no se usa arreglos
        //usar coleccion de arboles? miedo
        //se puede hacer insertall como metodo aux
        if (min == null || value < min.getRoot().getValue())
            min = t;
    }

    public static BinaryHeap createDefaultTest() {
        BinaryHeap f = new BinaryHeap();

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

        t = new NarioTree(13);
        t.putChildren(13, 22, 46);
        t.putChildren(46, 52);
        t.setDegree(2);
        f.getTrees().add(t);
        f.setMin(t);

        t = new NarioTree(18);
        t.putChildren(18, 76);
        t.setDegree(1);
        f.getTrees().add(t);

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

    public static void main(String[] args) {
        BinaryHeap f = BinaryHeap.createDefaultTest();
        System.out.println();
        System.out.println("min: " + f.extractMin());
        for (NarioTree t : f.getTrees()) {
            TNPrintUtil.print(t.getRoot());
        }

//        FiboHeap f = new FiboHeap();
//        for (int i = 1; i < 11 ; i++) {
//            f.insert(i * 10);
//        }
//        System.out.println();
    }
}
