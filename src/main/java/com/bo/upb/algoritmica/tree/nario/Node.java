package com.bo.upb.algoritmica.tree.nario;

import com.bo.upb.algoritmica.tree.print.nario.INode;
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
public class Node implements INode {
    private int value;
    private List<Node> children = new ArrayList<>();

    private String id; // solo para el print del docente
    private boolean viewed; // solo para el print del docente

    public Node(int value) {
        this.value = value;
        this.id = UUID.randomUUID().toString(); // agregar esta linea
    }

    @Override
    public String getValueToPrint() {
        return ""+value;
    }

    @Override
    public List<? extends INode> getChildrenToPrint() {
        return children;
    }

    public boolean isLeaf() {
        return children.isEmpty();
    }

}
