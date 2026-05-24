package com.bo.upb.algoritmica.list.simple;

import lombok.Getter;

/**
 * LinkedList
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class LinkedList {

    private Node first;

    @Getter
    private int size;

    public LinkedList() {
        first = null;
        size = 0;
    }

    public void add(int ...values) {
        for (int value : values) {
            add(value);
        }
    }
    public void add(int value) {
        if (first == null) {
            first = new Node(value);
            size = 1;
            return;
        }

        Node node = first;
        while (node.hasNext()) {
            node = node.getNext();
        }
        node.setNext(new Node(value));
        size++;
    }

    public int get(int index) throws Exception {
        if(index<0 || index>size-1)
            throw new Exception("index fuera de rango");
        int i=0;
        Node node=first;
        while(node!=null){
            if(i==index)
                return node.getValue();
            i++;
            node=node.getNext();
        }
        throw new Exception("No hay nada en esa posicion");
    }

    private int sum() {
        Node node= first;
        int n=0;
        while(node != null){
            n = n + node.getValue();
            node = node.getNext();
        }
        return n;
    }

    private int getSize2() {
        return 0;
    }

    private Integer max() {
        //devolver el valor maximo
        int max= Integer.MIN_VALUE;
        Node node= first;
        while(node != null) {
            if(node.getValue() > max) {
                max = node.getValue();
            }
            node = node.getNext();

        }
        return max;
    }

    private int quantityPairs(){
       // devolver la cantidad de pares
        Node node = first;
        int count=0;
        while(node != null) {
            if(node.getValue() %2==0){
                count++;
                node= node.getNext();
            }
        }
        return count;
    }

    public void remove(int value) {
        Node node = first;
        Node previous = null;

        while (node != null) {

            if (node.getValue() == value) {

                if (node == first) {
                    first = node.getNext();
                } else {
                    previous.setNext(node.getNext());
                }
                size--;
            } else {
                previous = node;
            }
            node = node.getNext();
        }
    }

    @Override
    public String toString() {
        String s = "";
        Node node = first;
        while (node != null) {
            s += node.getValue() + (node.hasNext() ? " -> " : "");
            node = node.getNext();
        }

        return s;
    }

    public static void main(String[] args) throws Exception {
        LinkedList l = new LinkedList();
        l.add(10);
        l.add(20);
        l.add(30);
        l.add(0);
        l.add(4, 4, 5, 4, 6);
        //System.out.println(l);
        l.remove(4);
        System.out.println(l);

 //       System.out.println(l.get(2));
         System.out.println(l.sum());
//        System.out.println(l.getSize2());
//        System.out.println(l.max());
//        System.out.println(l.quantityPairs());
    }
}