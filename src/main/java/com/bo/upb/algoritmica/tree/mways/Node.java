package com.bo.upb.algoritmica.tree.mways;

import com.bo.upb.algoritmica.tree.print.nario.INode;
import lombok.Getter;
import lombok.Setter;

import java.util.Arrays;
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
public class Node implements INode {
    private Integer[] values;
    private Node[] ways;

    private String id; // solo para el print del docente
    private boolean viewed; // solo para el print del docente

    // m: cantidad de vias
    public Node(int m, int firstValue) {
        values = new Integer[m - 1];
        ways = new Node[m];
        values[0] = firstValue;
        this.id = UUID.randomUUID().toString(); // agregar esta linea
    }

    @Override
    public String getValueToPrint() {
        String valuesStr = "";
        for (int i = 0; i < values.length; i++) {
            valuesStr += (ways[i] == null ? "|" : "║") + (values[i] == null ? "_" : values[i]);
        }
        valuesStr += (ways[ways.length - 1] == null ? "|" : "║");
        return valuesStr;
    }

    @Override
    public List<? extends INode> getChildrenToPrint() {
        return Arrays.stream(ways).filter(w -> w != null).toList();
    }

    @Override
    public boolean isLeaf() {
        return Arrays.stream(ways).allMatch(w -> w == null);
    }

    public boolean isFull() {
        return Arrays.stream(values).allMatch(value -> value != null);
    }

    public Integer getValue(int pos){ return values[pos];}

    public void setValue(int pos,Integer value){ values[pos]= value;}
    public Node getWay(int pos){ return ways[pos];}

    public void setWay(int pos,Node node){ ways[pos]= node;}

}
