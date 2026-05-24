package com.bo.upb.algoritmica.tree.binarystr;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Node
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@Getter
@Setter
//@ToString
public class Node {

    private String value;

    private Node left;

    private Node right;

    private String id; // solo para el print del docente
    private boolean viewed; // solo para el print del docente

    public Node(String value) {
        this.value = value;
        this.id = UUID.randomUUID().toString(); // agregar esta linea
    }

    public boolean isLeaf() {
        return left == null && right == null;
    }

    public boolean hasTwoSon() {
        return left != null && right != null;
    }

    public List<Node> getChildren() {
        List<Node> children = new ArrayList<>(2);
        if (left != null)
            children.add(left);
        if (right != null)
            children.add(right);

        return children;
    }

    @Override
    public String toString() {
        return "Node{" +
                "value=" + value +
                ", left=" + (left != null ? left.getValue() : null) +
                ", right=" + (right != null ? right.getValue() : null) +
                '}';
    }
}
