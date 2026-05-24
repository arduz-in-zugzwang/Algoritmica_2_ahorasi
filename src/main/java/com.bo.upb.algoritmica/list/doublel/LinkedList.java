package com.bo.upb.algoritmica.list.doublel;

import lombok.Getter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LinkedList
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class LinkedList {

    private Node first;

    private Node last;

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
            last = first;
            size = 1;
            return;
        }

        Node nuevo = new Node(value);
        last.setNext(nuevo);
        nuevo.setPrev(last);
        last = nuevo;
        size++;
    }

    //añadir un valor dependiendo si es mayor o menor que algun otro, por eso es ordenado
    public void addSorted(int value) {
        if (first == null) {
            first = new Node(value);
            last = first;
            size = 1;
            return;
        }

        Node nuevo = new Node(value);
        if (value < first.getValue()){ // al inicio, comparar el valor entero
            nuevo.setNext(first);
            first.setPrev(nuevo);
            first =nuevo;
        } else if (value > last.getValue()){
            nuevo.setNext(last); //siguiente
            last.setPrev(nuevo); //anterior
            last =nuevo;         //actualizar
        } else {
            Node node=first;
            while (node != null){
                if (value < node.getValue())
                    break;
                node= node.getNext();
            }
            Node prev= node.getPrev();
            node.getPrev().setNext(nuevo);
            nuevo.setNext(node);
            node.setPrev(nuevo);
            nuevo.setPrev(prev);
        }


//        last.setNext(nuevo);
//        nuevo.setPrev(last);
//        last = nuevo;
        size++;
    }

    public int get(int index) throws Exception {
        if (index < 0 || index > size - 1)
            throw new Exception("index fuera de rango");

        Node node = first;
        while (node != null) {
            if (index == 0)
                return node.getValue();
            index--;
            node = node.getNext();
        }
        throw new Exception("No hay esa posicion");
    }

    private int sum() {
        Node node= first;
        int suma=0;
        while (node != null){
            suma += node.getValue();
            node= node.getNext();
        }
        return suma;
    }

    private int getSize2() {
        return 0;
    }

    private Integer max() {
        int max = Integer.MIN_VALUE;
        int count = 0;
        Node node = first;
        while (node != null) {
            if (node.getValue() % 2 == 0)
                count++;
            node = node.getNext();
        }
        return count;
    }
    private int quantityPairs() {
        // implement
        Node node= first;
        int par=0;
        while (node != null){
            if (node.getValue() %2==0){
                par ++;
            }
            node = node.getNext();
        }
        return par;
    }

    public void printReverse() {
        Node node = last;
        while (node != null) {
            System.out.print(node.getValue());
            if (node.getPrev() != null)
                System.out.print(" <-> ");
            node = node.getPrev();
        }
        System.out.println();   // salto de línea al final
    }

    public void remove(int value) {
        Node node = first;

        while (node != null) {
            //seleccionar el valor que quiero sacar
            if (node.getValue() == value) {

                if (node == first) {
                    first = node.getNext();
                    if (first != null) {
                        first.setPrev(null);
                    } else {
                        last = null; // lista quedó vacía
                    }
                }

                else if (node == last) {
                    last = node.getPrev();
                    last.setNext(null);
                }

                else {
                    Node prev = node.getPrev();
                    Node next = node.getNext();

                    prev.setNext(next);
                    next.setPrev(prev);
                }

                size--;
                return; // elimina solo el primero que encuentre
            }

            node = node.getNext();
        }
    }

    public boolean areAllPsitives(){
        Node node= first;
        while(node != null){
            if (node.getValue()*-1>0){
                return false;
            }
            node= node.getNext();
        }
        return true;
    }

    //verificar si mi lista esta ordenada
    public boolean isSorted(){
        Node node= first;
        //int comparar= node.getNext().getValue();
        while (node.getNext() != null){
            if (node.getValue() > node.getNext().getValue() ){
                return false;
            }
            node= node.getNext();
            //i++;
        }
        return true;
    }

    //devolver un arreglo
    public int[] toArray(){
        Node node= first;
        int[] arreglo= new int[size];
        int i=0;
        while (node != null){
            arreglo[i] = node.getValue();
            i++;
            node = node.getNext();
        }
        return arreglo;
    }

    @Override
    public String toString() {
        String s = "";
        Node node = first;
        while (node != null) {
            if (s.isEmpty()) { // primer nodo
                s += node.getValue();
            } else { // del segundo en adelante
                if (node.hasPrev() && node.getPrev().hasNext()) {
                    s += " <-> " + node.getValue();
                }
            }
            node = node.getNext();
        }

        return s;
    }

    public static void main(String[] args) throws Exception {
        LinkedList l = new LinkedList();
//        l.add(10);
//        l.add(20);
//        l.add(30);
//        l.add(40);
        l.add(10, 0, 4, -409, 50);
 //       l.addSorted(25);
        System.out.println(l);
        l.printReverse();
//        System.out.println(l.areAllPsitives());

//        System.out.println(l.isSorted());
//        System.out.println(Arrays.toString(l.toArray()));
////        System.out.println(l.get(2));
////        System.out.println(l.max());
//        System.out.println(l.quantityPairs());

//        l.remove(4);
//        System.out.println(l);

//        System.out.println(l.get(2));
        System.out.println(l.sum());
//        System.out.println(l.getSize2());
//        System.out.println(l.max());
    }
}
