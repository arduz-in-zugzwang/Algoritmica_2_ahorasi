package com.bo.upb.algoritmica.tree.binarystr;

import com.bo.upb.algoritmica.tree.binarystr.print.TBPrint;
import com.bo.upb.algoritmica.tree.binarystr.print.TBPrintUtil;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * BinaryTree
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class BinaryTree implements TBPrint {
    @Getter
    @Setter
    private Node root;

    @Getter
    private int size;

    public BinaryTree() {
        root = null;
        size = 0;
    }

    public BinaryTree(String valueRoot) {
        root = new Node(valueRoot);
        size = 1;
    }

    public void putChildren(String valueParent, String valueLeft, String valueRight) {
        Node parent = getNode(valueParent, root);
        if (parent != null) {
            if (valueLeft != null) {
                parent.setLeft(new Node(valueLeft));
                size++;
            }
            if (valueRight != null) {
                parent.setRight(new Node(valueRight));
                size++;
            }
        }
    }

    public void putRoot(String value) {
        root = new Node(value);
        size = 1;
    }

    public void putLeft(String valueParent, String value) {
        Node parent = getNode(valueParent, root);
        if (parent != null) {
            parent.setLeft(new Node(value));
            size++;
        }
    }

    public void putRight(String valueParent, String value) {
        Node parent = getNode(valueParent, root);
        if (parent != null) {
            parent.setRight(new Node(value));
            size++;
        }
    }

    public Node getNode(String valueToSearch, Node node) {
        if (node == null)
            return null;

        if (node.getValue().equals(valueToSearch))
            return node;

        if (node.isLeaf())
            return null;

        Node left = getNode(valueToSearch, node.getLeft());
        if (left != null)
            return left;
        return getNode(valueToSearch, node.getRight());
    }

    public int getSizeRecursivo(Node node) {
        if (node == null)
            return 0;
        if (node.isLeaf())
            return 1;

        int left= getSizeRecursivo(node.getLeft());
        int right= getSizeRecursivo(node.getRight());
        return Math.max(left,right)+1 ;
    }

    public int calcExpresion(Node node){
        int left;
        if (Character.isDigit(node.getLeft().getValue().charAt(0))) {
            left = Integer.parseInt(node.getLeft().getValue());
        } else {
            left = calcExpresion(node.getLeft());
        }
      int right;
        if (Character.isDigit(node.getRight().getValue().charAt(0))) {
            right = Integer.parseInt(node.getRight().getValue());
        } else {
            right = calcExpresion(node.getRight());
        }
        int result=0;
        if (node.hasTwoSon()){
            if (node.getValue() == "^"){
                result= (int) Math.pow(left, right);
//                System.out.println(result);
            } else if (node.getValue() == "*") {
                result= left*right;
//                System.out.println(result);
            } else if (node.getValue() == "-") {
                result= left-right;
            } else if (node.getValue() == "+") {
                result= left+right;
            }

        }
        return result;
    }

    public void print(Node node) {
        if (node == null)
            return;
        System.out.println(node.getValue());
        print(node.getLeft());
        print(node.getRight());
    }

    public Node convertirStr(String values, int[] index) {
        if (index[0] >= values.length()) return null;

        char c = values.charAt(index[0]);
        index[0]++;
//        System.out.println(c);
        if (c== '.')
            return null;

        Node node= new Node(String.valueOf(c));
        node.setLeft(convertirStr(values, index));
        node.setRight(convertirStr(values, index));
        return node;
    }

    public void mirror(Node node){
        if (node==null) return;
        Node aux= node.getLeft();
        node.setLeft(node.getRight());
        node.setRight(aux);

        mirror(node.getLeft());
        mirror(node.getRight());
    }

    public static void main(String[] args) {
        BinaryTree t;

//        t = new BinaryTree("20");
//        t.putChildren("20", "16", "19");
//        t.putChildren("16", null, "10");
//        t.putChildren("10", "4", "9");
//        t.putChildren("19", "7", "8");
//        TBPrintUtil.print(t);
//checar ADD BST
        // xb..zu..t.u..
        t= new BinaryTree("+");
        t.putChildren("+","-","^");
        t.putChildren("-","3","*");
        t.putChildren("^","4","0");
        t.putChildren("*","2","1");
        TBPrintUtil.print(t);
        System.out.println("Espejito rebotin: ");
        t.mirror(t.root);
        TBPrintUtil.print(t);
//        System.out.println(t.calcExpresion(t.root));
//        System.out.println("Tamaño recursivo: " + t.getSizeRecursivo(t.root));
        String values = "abh...ko..nl..o.au..";
        int[] index = {0};
        t.root = t.convertirStr(values, index);
        TBPrintUtil.print(t);
//        String values = "abh...ko..nl..a.."; ---> esta huevadita ya estaba
        //String values = "abh...ko..nl..o..a..";---> el que le salio a Uziel
        //Este es el del día del pre examen
    }

}
