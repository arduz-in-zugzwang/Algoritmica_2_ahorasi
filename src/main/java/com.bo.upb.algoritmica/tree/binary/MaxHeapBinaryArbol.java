package com.bo.upb.algoritmica.tree.binary;

import com.bo.upb.algoritmica.tree.binary.print.TBPrint;
import com.bo.upb.algoritmica.tree.binary.print.TBPrintUtil;
import lombok.Getter;
import lombok.Setter;

/**
 * AVLTree
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class MaxHeapBinaryArbol implements TBPrint {
    @Getter
    @Setter
    private Node root;

    @Getter
    private int size;

    public MaxHeapBinaryArbol() {
        root = null;
        size = 0;
    }

    public void swap(int value1, int value2){
        Node node1 = getNode(value1, root);
        Node node2 = getNode(value2, root);
        int aux = node1.getValue();
        node1.setValue(node2.getValue());
        node2.setValue(aux);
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

    public void addMaxHeap(int ...values){
        for (int value : values) {
            addMaxHeap(value);
        }
    }

    public void addMaxHeap(int value){
        insertByLevels(value);
        boolean changed = true;
        while(changed){
            changed = bubbleUp(root);
        }
    }

    private boolean bubbleUp(Node node){
        if (node == null || node.isLeaf()) return false;

        boolean swapped = false;

        if (node.getLeft() != null && node.getLeft().getValue() > node.getValue()){
            swap(node.getLeft().getValue(), node.getValue());
            swapped = true;
        }
        if (node.getRight() != null && node.getRight().getValue() > node.getValue()){
            swap(node.getRight().getValue(), node.getValue());
            swapped = true;
        }

        boolean left = bubbleUp(node.getLeft());
        boolean right = bubbleUp(node.getRight());

        return swapped || left || right;
    }

    public boolean isPerfect(){
        int sizeEsperado= (int) Math.pow(2, depth(root))-1; //cuantos nodos espero que tenga el arbol
        //---->Math.pow(2, depth(root))-1; == instruccion
        return sizeEsperado== this.size; //devolveme el tamaño esperado
    }

    public void insertByLevels(int ...valueToInserts){
        for (int value: valueToInserts){
            insertByLevels(value);
        }
    }

    public void insertByLevels(int valueToInsert) {
        if (root == null) {
            root = new Node(valueToInsert);
            size++;
            return;
        }
        int levelEsperado;
        if (isPerfect())
            levelEsperado = depth(root) - 1;
        else
            levelEsperado = depth(root) - 2;

        insertByLevels(root, valueToInsert, 0, levelEsperado);
    }
    //int level es para que incremente y luego se compare con el nivel esperado
    public boolean insertByLevels(Node node, int valueToInsert, int level, int levelEsperado) {
        //insertas nodo: true, no insertas algo= false
        if (level == levelEsperado) {
            if (node.getLeft() == null) {
                node.setLeft(new Node(valueToInsert));
                size++;
                return true;
            } else if (node.getRight() == null) {
                node.setRight(new Node(valueToInsert));
                size++;
                return true;
            }
            return false;
        }
        //llamar recursivamente
        boolean left = insertByLevels(node.getLeft(), valueToInsert, level + 1, levelEsperado);
        if (left)
            return true;
        return insertByLevels(node.getRight(), valueToInsert, level + 1, levelEsperado);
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
        MaxHeapBinaryArbol t = new MaxHeapBinaryArbol();
        t.addMaxHeap(10,20,30,40,50, 60, 70, 80);

        TBPrintUtil.print(t);
        System.out.println("Arbol binario completo: "+t.arbolBinarioCompleto(t.root));
//        System.out.println("Max Heap supuestamente bn: ");
    }

    }


