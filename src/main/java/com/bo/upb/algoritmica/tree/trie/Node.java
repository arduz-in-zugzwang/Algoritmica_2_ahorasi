package com.bo.upb.algoritmica.tree.trie;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Arrays;
import java.util.UUID;

/**
 * Node
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@Getter
@Setter
public class Node {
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

//    @Override
    public String getValueToPrint(){
        return endWord ? ""+value+"." : ""+value;
    }

    public boolean isLeaf() {
        return Arrays.stream(children).allMatch(n -> n == null);
    }

    public int getChildrenLenght() {
        return (int)Arrays.stream(children).filter(n -> n != null).count();
    }

    @Override
    public String toString() {
        String devolver = endWord ? ""+value+"." : ""+value;
        return "Node{" +
                "value=" + value +
                ", endWord=" + endWord+"." +
                ", children=" + children +
                '}';
    }
}
