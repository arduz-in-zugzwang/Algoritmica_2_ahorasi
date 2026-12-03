package com.bo.upb.algoritmica.tree.generic;

import lombok.AllArgsConstructor;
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
@AllArgsConstructor
public class Node<T> {
    private T value;
    private List<Node<T>> children = new ArrayList<>();

    private String id; // solo para el print del docente
    private boolean viewed; // solo para el print del docente

    public Node(T value) {
        this.value = value;
        this.id = UUID.randomUUID().toString(); // agregar esta linea
    }

    public boolean isLeaf() {
        return children.isEmpty();
    }

}
