package com.bo.upb.algoritmica.tree.trie;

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
    private char value;
    private boolean endWord;
    private Node[] children = new Node[26]; // 26 espacios A - Z

    private String id; // solo para el print del docente
    private boolean viewed; // solo para el print del docente

    public Node(char value, boolean endWord) {
        this.value = value;
        this.endWord = endWord;
        this.id = UUID.randomUUID().toString(); // agregar esta linea
    }

    @Override
    public String getValueToPrint() {
        return endWord ? ""+value +".": ""+value;
    }

    @Override
    public List<? extends INode> getChildrenToPrint() {
        return Arrays.stream(children).filter(n -> n != null).toList();
    }

    public boolean isLeaf() {
        return Arrays.stream(children).allMatch(n -> n == null);
    }

    @Override
    public String toString() {
        return "Node{" +
                "value=" + value +
                ", endWord=" + endWord +
                ", children=" + children +
                '}';
    }
}
