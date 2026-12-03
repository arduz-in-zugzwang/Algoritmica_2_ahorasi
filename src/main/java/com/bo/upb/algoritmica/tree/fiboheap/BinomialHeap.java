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
public class BinomialHeap {

    @Getter
    private List<NarioTree> trees = new ArrayList<>();
    @Setter
    private NarioTree min;

    public void insert(int value) {
        NarioTree t = new NarioTree(value);
        t.setDegree(0);
        trees.add(0, t);

        // Fusionar arboles del mismo grado
        NarioTree[] arrayAux = cleanUp();

        trees.clear();
        trees.addAll(Arrays.stream(arrayAux)
                .filter(tree -> tree != null).toList());

        updateMin();
    }

    public int extractMin() {

        if (min == null) {
            throw new IllegalStateException("Heap vacio");
        }

        int valueResult = min.getRoot().getValue();

        // Los hijos del minimo pasan a ser nuevos arboles
        for (Node child : min.getRoot().getChildren()) {
            NarioTree t = new NarioTree(child);

            t.setDegree(child.getChildren().size());

            trees.add(t);
        }

        trees.remove(min);
        min = null;

        NarioTree[] arrayAux = cleanUp();

        trees.clear();
        trees.addAll(Arrays.stream(arrayAux)
                .filter(t -> t != null).toList());

        updateMin();

        return valueResult;
    }

    private void updateMin() {

        min = null;

        for (NarioTree t : trees) {
            if (min == null ||
                    t.getRoot().getValue() < min.getRoot().getValue()) {

                min = t;
            }
        }
    }

    private NarioTree[] cleanUp() {

        int maxDegree = trees.stream()
                .mapToInt(NarioTree::getDegree)
                .max().orElse(0);

        NarioTree[] arrayAux =
                new NarioTree[maxDegree + trees.size() + 1];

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

            t1.getRoot().getChildren().add(0, t2.getRoot());

            t1.setDegree(t1.getDegree() + 1);
            t1.setSize(t1.getSize() + t2.getSize());

            return t1;

        } else {

            t2.getRoot().getChildren().add(0, t1.getRoot());

            t2.setDegree(t2.getDegree() + 1);
            t2.setSize(t1.getSize() + t2.getSize());

            return t2;
        }
    }

    //se imprime vertical es lograr una impresion horizontal
    //podemos determinar el tanto de espacio si queremos
    //el print void esta en TNPRINUTIL

    public static void main(String[] args) {
        BinomialHeap f = new BinomialHeap();
        int []values={5,-1,3,5,7,8,9};
        System.out.println();
        for (int value : values) {
            f.insert(value);
        }
//        TNPrintUtil.printAll(f.getTrees().stream()
//                .map(NarioTree::getRoot).toList());




//        System.out.println();
//        for (NarioTree t : f.getTrees()) {
//            TNPrintUtil.print(t.getRoot());
//            System.out.println("size: "+t.getSize());
//            System.out.println("degree: "+t.getDegree());
//            System.out.println();
//        }
//        FiboHeap f = new FiboHeap();
//        for (int i = 1; i < 11 ; i++) {
//            f.insert(i * 10);
//        }
//        System.out.println();
    }
}