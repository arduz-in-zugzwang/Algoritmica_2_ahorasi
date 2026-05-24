package com.bo.upb.algoritmica.tree.binary;

import com.bo.upb.algoritmica.tree.binary.print.TBPrint;
import com.bo.upb.algoritmica.tree.binary.print.TBPrintUtil;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * AVLTree
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class AVLTree implements TBPrint {
    @Getter
    @Setter
    private Node root;

    @Getter
    private int size;

    public AVLTree() {
        root = null;
        size = 0;
    }

    private void addBST(int value) {
        if (root == null) {
            root = new Node(value);
            size = 1;
            return;
        }
        Node node = root;
        while (node != null) {
            if (value < node.getValue()) {
                if (node.getLeft() == null) {
                    node.setLeft(new Node(value));
                    size++;
                    return;
                }
                node = node.getLeft();
            } else { // mayor
                if (node.getRight() == null) {
                    node.setRight(new Node(value));
                    size++;
                    return;
                }
                node = node.getRight();
            }
        }
    }

    public Node getNode(int valueToSearch, Node node) {
        if (node == null)
            return null;

        if (node.getValue() == valueToSearch)
            return node;

        if (node.isLeaf())
            return null;

        Node left = getNode(valueToSearch, node.getLeft());
        if (left != null)
            return left;
        return getNode(valueToSearch, node.getRight());
    }

    public int depth(Node node) {
        if (node == null)
            return 0;
        if (node.isLeaf())
            return 1;

        return Math.max(depth(node.getLeft()), depth(node.getRight())) + 1;
    }

    public void addAVL(int ...values) {
        for (int value : values) {
            addAVL(value);
        }
    }
    public void addAVL(int value) {
        addBST(value);
        balance(root, null);
    }

    public int balance(Node node, Node parent) {
        if (node == null)
            return 0;
        if (node.isLeaf())
            return 1;

        int izq = balance(node.getLeft(), node);
        int der = balance(node.getRight(), node);
        int fe = der - izq;
        //System.out.println("node: " + node.getValue() + " fe: " + fe);
        //si es -2 girar a la derecha
        //si es 2 girar a la izquierda
        if (fe == -2) {
            if (parent == null) {
                root = rotateRight(node);
            } else {
                parent.setLeft(rotateRight(node));
                return depth(parent.getLeft());
            }
        } else if (fe == 2) {
            if (parent == null) {
                root = rotateLeft(node);
            } else {
                parent.setRight(rotateLeft(node));
                return depth(parent.getRight());
            }
        }

        return Math.max(izq, der) + 1;
    }

    public boolean isEquilibrated(Node node) {
        if (node == null) return true;

        int left = depth(node.getLeft());
        int right = depth(node.getRight());
        int operacion = right - left;

        if (operacion == -1 || operacion == 0 || operacion == 1) {
            return isEquilibrated(node.getLeft()) && isEquilibrated(node.getRight());
        } else {
            return false;
        }
    }

    private Node rotateLeft(Node node) { // der desbalanceado
        Node child = node.getRight();

        int dChildLeft = depth(child.getLeft());
        int dChildRight = depth(child.getRight());
        if (dChildLeft > dChildRight) {
            node.setRight(rotateRight(child));
            child = node.getRight();
        }
        System.out.println("rotateLeft: " + node.getValue());

        Node auxChildLeft = child.getLeft();
        child.setLeft(node);
        node.setRight(auxChildLeft);
        return child;
    }
    private Node rotateRight(Node node) { // izq desbalanceado
        Node child = node.getLeft();

        int dChildLeft = depth(child.getLeft());
        int dChildRight = depth(child.getRight());
        if (dChildRight > dChildLeft) {
            node.setLeft(rotateLeft(child));
            child = node.getLeft();
        }
        System.out.println("rotateRight: " + node.getValue());

        Node auxChildRight = child.getRight();
        child.setRight(node);
        node.setLeft(auxChildRight);
        return child;
    }

    public boolean arbolBinarioCompleto(Node node){
        if (node== null) return true;
        if (node.isLeaf()) return true;

        int left= depth(node.getLeft());
        int right= depth(node.getRight());

        if (left > right +1 || right> left) {
            return false;
        }

        return arbolBinarioCompleto(node.getLeft()) && arbolBinarioCompleto(node.getRight());
    }

    public boolean padreeHijos(Node node, int a, int b, int c){
        if (node == null) return false;
        if (node.isLeaf()) return false;

        if (node.hasTwoSon()) {
            if ((node.getValue()==a && node.getLeft().getValue()==b && node.getRight().getValue()==c)
                    || (node.getValue()==a && node.getLeft().getValue()==c && node.getRight().getValue()==b)){
                return true;
            } else if ((node.getValue() == b && node.getLeft().getValue() == a && node.getRight().getValue() == c) ||
                    (node.getValue()==b && node.getLeft().getValue()==c && node.getRight().getValue()==a)) {
                return true;
            } else if ((node.getValue() == c && node.getLeft().getValue() == b && node.getRight().getValue() == a)
                    || (node.getValue()==c && node.getLeft().getValue()==a && node.getRight().getValue()==b)) {
                return true;
            }
        }

        boolean left = padreeHijos(node.getLeft(), a, b, c);
        if (left) return true;
        return padreeHijos(node.getRight(), a, b, c);
    }

    public static void main(String[] args) {
        AVLTree t = new AVLTree();
        t.addAVL(10, 5, 15, 3, 7, 12, 18);
        TBPrintUtil.print(t);
        System.out.println("Arbol binario completo: "+t.arbolBinarioCompleto(t.root));
    }

}
