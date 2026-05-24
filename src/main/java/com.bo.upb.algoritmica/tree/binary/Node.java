package com.bo.upb.algoritmica.tree.binary;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
//Esto no debe tener lógica
public class Node {

    private int value;
    private Node left;
    private Node right;
    private String id; // solo para el print del docente
    private boolean viewed; // solo para el print del docente

    public Node(int value) {
        this.value = value;
        this.id = UUID.randomUUID().toString();
    }

    public boolean isLeaf() {
        return left == null && right== null;
    }

    public boolean hasTwoSon() {
        return left != null && right != null;
    }

    public boolean hasOnlyOneSon() {
        return !isLeaf() && !hasTwoSon();
    }

    public Node getUniqueChild() {
        if (left == null && right != null){
            return right;
        } else if (left != null && right == null){
            return left;
        }
        return null;
    }

    public void deleteUniqueChild() {
        if (left == null && right != null){
            right = null;
        } else if (left != null && right == null){
            left = null;
        }
    }

    public List<Node> getChildren() {
        List<Node> children = new ArrayList<>(2);
        if (left != null)
            children.add(left);
        if (right != null)
            children.add(right);

        return children;
    }

    public static void main() {
        Node node10= new Node(10);
        Node node20= new Node(10);
        Node node30= new Node(10);
        node10.setRight(node20);
        node20.setLeft(node30);
        System.out.println("");
    }
}
