package com.bo.upb.algoritmica.list.doublel;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Node {

    private int value;
    private Node next;
    private Node prev;

    public Node(int value) {
        this.value = value;
    }

    public boolean hasNext() {
        return next != null;
    }
    public boolean hasPrev() {
        return prev != null;
    }

    @Override
    public String toString() {
        return "Node{" +
                "value=" + value +
                ", next=" + (next != null ? next.getValue() : null) +
                ", prev=" + (next != null ? prev.getValue() : null) +
                '}';
    }
}
