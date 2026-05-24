package com.bo.upb.algoritmica.tree.nario;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor

public class Node {

    private int value;
    private List<Node> children;
    private String id; // solo para el print del docente
    private boolean viewed; // solo para el print del docente

    public Node(int value) {
        this.value = value;
        this.children= new ArrayList<>(0);
        this.id = UUID.randomUUID().toString(); // agregar esta linea
    }

    public boolean isLeaf() {
        return children.isEmpty();
    }

    @Override
    public String toString() {
        String childrenStr = "";

        for (Node child :children) {
            childrenStr += child.getValue() + " ";
        }

        childrenStr = childrenStr.trim();

        return "Node(" +
                "value=" + value +
                ", children=[" + childrenStr + "]" +
                '}';
    }
}
