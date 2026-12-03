package com.bo.upb.algoritmica.tree.generic;

import com.bo.upb.algoritmica.tree.generic.print.TNPrint;
import com.bo.upb.algoritmica.tree.generic.print.TNPrintUtil;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * NarioTree
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@NoArgsConstructor
public class NarioTree<T> implements TNPrint {

    @Getter
    @Setter
    private Node<T> root;

    @Getter
    private int size; // cantidad de nodos

    public NarioTree(T valueRoot) {
        root = new Node(valueRoot);
        size = 1;
    }

    public void putChildren(T valueParent, T ...values) {
        Node parent = getNode(valueParent, root);
        if (parent == null)
            return;

        for (T value : values) {
            parent.getChildren().add(new Node(value));
            size++;
        }
    }

    public Node<T> getNode(T valueToSearch, Node<T> node) {
        if (node == null) // para cuando el arbol esta vacio
            return null;

        if (node.getValue() == valueToSearch)
            return node;

        for (Node<T> child : node.getChildren()) {
            Node<T> aux = getNode(valueToSearch, child);
            if (aux != null)
                return aux;
        }

        return null;
    }

    public static void main(String[] args) {
        NarioTree<Integer> t = new NarioTree();
        t = new NarioTree<Integer>(1);
        t.putChildren(1, 10, 20, 30);
        t.putChildren(10, 5, 12, 13);
        t.putChildren(12, 3, 7);
        t.putChildren(30, 11, 18);
        t.putChildren(18, 4);
        TNPrintUtil.print(t);
        System.out.println();

        NarioTree<String> ts;
        ts = new NarioTree<String>("A");
        ts.putChildren("A", "10", "20", "30");
        ts.putChildren("10", "5", "12", "13");
        ts.putChildren("12", "3", "7");
        ts.putChildren("30", "11", "18");
        ts.putChildren("18", "4");
        TNPrintUtil.print(ts);
    }
}
