package com.bo.upb.algoritmica.tree.nario;

import com.bo.upb.algoritmica.tree.print.nario.TNPrintUtil;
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
public class NarioTree {

    @Getter
    @Setter
    private Node root;

    @Getter
    @Setter
    private int size; // cantidad de nodos

    @Getter @Setter
    private int degree; // grado para fibonacci heap

    public NarioTree(int valueRoot) {
        root = new Node(valueRoot);
        size = 1;
    }
    public NarioTree(Node nodeRoot) {
        root = nodeRoot;
    }

    public int depth(Node node) {
        if (node.isLeaf())
            return 1;
        int max = 0;
        for (Node child : node.getChildren()) {
            max = Math.max(max, depth(child));
        }
        return max + 1;
    }

    public void putChildren(int valueParent, int ...values) {
        Node parent = getNode(valueParent, root);
        if (parent == null)
            return;

        for (int value : values) {
            parent.getChildren().add(new Node(value));
            size++;
        }
    }

    public Node getNode(int valueToSearch, Node node) {
        if (node == null) // para cuando el arbol esta vacio
            return null;

        if (node.getValue() == valueToSearch)
            return node;

        for (Node child : node.getChildren()) {
            Node aux = getNode(valueToSearch, child);
            if (aux != null)
                return aux;
        }

        return null;
    }

    public boolean esNieto(int value, int level, Node node) {
        if (node == null) // para cuando el arbol esta vacio
            return false;

        if (node.getValue() == value) {
            if (level <= 0)
                return true;
        }

        for (Node child : node.getChildren()) {
            boolean flag = esNieto(value, level - 1, child);
            if (flag)
                return true;
        }
        return false;
    }

    // N-ario
    // Funcion que retorne el grado del árbol
    //   (máxima cantidad de hijos que tiene un nodo)

    // Funcion que retorne true si el árbol n-ario es binario.

    public static void main(String[] args) {
        NarioTree t = new NarioTree();

        t = new NarioTree(1);
        t.putChildren(1, 10, 20, 30);
        t.putChildren(10, 5, 12, 13);
        t.putChildren(12, 3, 7);
        t.putChildren(30, 11, 18);
        t.putChildren(18, 4);
        TNPrintUtil.print(t.root);

        System.out.println(t.esNieto(30, 2, t.root));
        System.out.println(t.esNieto(20, 2, t.root));
        System.out.println(t.esNieto(11, 2, t.root));
        System.out.println(t.esNieto(7, 2, t.root));
    }
}
