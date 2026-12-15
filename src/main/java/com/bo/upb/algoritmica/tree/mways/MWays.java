package com.bo.upb.algoritmica.tree.mways;

//import com.bo.upb.algoritmica.sort.SortUtil; eso era para el sort
import com.bo.upb.algoritmica.tree.print.nario.INode;
import com.bo.upb.algoritmica.tree.print.nario.TNPrintUtil;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * MWays
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class MWays {

    @Getter
    private Node root;
    private int size;
    private static int m; // cantidad de vias

    public MWays(int m) {
        this.m = m;
    }

    public void addAll(int ...values) {
        for (int value : values) {
            add(value);
        }
    }
    public void add(int value) {
        if (root == null) {
            root = new Node(m, value);
            size++;
            return;
        }

        Node node = root;
        while (node != null) {
            if (!node.isFull()) { // insertar ordenado
                insertSorted(node.getValues(), value);
                return;
            }

            int pos = getPosWay(node, value);
            if (node.getWays()[pos] == null) {
                node.getWays()[pos] = new Node(m, value);
                size++;
                return;
            }

            node = node.getWays()[pos];
        }
    }

    private int getPosWay(Node node, int valueToInsert) {
        for (int i = 0; i < node.getValues().length; i++) {
            if (valueToInsert < node.getValues()[i])
                return i;
        }
        return m - 1;
    }

    public void insertSorted(Integer[] values, int valueToInsert) {
        int posToInsert = 0;
        for (int i = 0; i < values.length; i++) {
            if (values[i] == null) {
                posToInsert = i;
                break;
            }
        }
        values[posToInsert] = valueToInsert;

        for (int j = posToInsert; j > 0 ; j--) {
            if (values[j] < values[j - 1]) {
                swap(values, j, j - 1);
            } else {
                break;
            }
        }
    }

    // funcion que permite intercambiar elementos de un array
    public static void swap(Integer[] values, int i, int j) {
        int temp = values[i];
        values[i] = values[j];
        values[j] = temp;
    }

    public static void preOrder(Node node){
        if (node == null) return;
        System.out.println(node.getValueToPrint());
        for (int i = 0; i < m; i++) {
            preOrder(node.getWay(i));
        }
    }

    //tarea: obtener la suma de todos los valores PARA LA CASITA!!!!!!!

    public static Integer max(Node node){
        if (node == null) return Integer.MIN_VALUE;

        int max = node.getValue(0);
        for (int i = 0; i < m-1; i++) {
            if (node.getValue(i) != null) { //porque no siempre todas las casillas están llenas
                max= Math.max(max, node.getValue(i));
            }
        }
        if (node.isLeaf()) return max;

        for (int i = 0; i < m; i++) {
            int resultVia= max(node.getWay(i));
            max= Math.max(max,resultVia);
        }

        return max;
    }

    public static Integer maxv2(Node node){
        if (node == null) return Integer.MIN_VALUE;

        int max = Arrays.stream(node.getValues()).filter(v -> v != null)
                .mapToInt(v -> v.intValue()).max().orElse(Integer.MIN_VALUE);

        if (node.isLeaf()) return max;

        //este logica era para recorrer todos los nodos pero en realidad
        //nosotros sabremos que el valor max siempre esta a la derecha
        //entonces lo mejor es hacerlo iterativo con un ---while---
//        for (int i = 0; i < m; i++) {
//            int resultVia= max(node.getWay(i));
//            max= Math.max(max,resultVia);
//        }

        while (node.getWay(m-1) != null){
            node= node.getWay(m-1);
        }

        return Arrays.stream(node.getValues()).filter(v -> v != null)
                .mapToInt(v -> v.intValue()).max().orElse(Integer.MIN_VALUE);
    }

    public int sum(Node node) {
        if (node == null)
            return 0;
        int sum = Arrays.stream(node.getValues())
                .filter(v -> v != null)
                .mapToInt(v -> v.intValue()).sum();
        if (node.isLeaf())
            return sum;

        for (Node way : node.getWays()) {
            sum += sum(way);
        }
        return sum;
    }

    public static boolean contiene(Node node, int value) {
        for (int i = 0; i < node.getValues().length; i++) {
            if (node.getValue(i) != null && node.getValue(i) == value) {
                return true;
            }
        }
        return false;
    }

    public static boolean haveSameFather(int x, int y, Node node){
        if (node == null) return false;
//        int suma =0;
//        int valor = node.getValue(0);
        for (int i = 0; i < m; i++) {
            Node child = node.getWay(i);
//            System.out.println(node.getWay(i).getValue(i)); // por alguna razon dio 10 y 70
//                System.out.println(node.getValue(i)); //valores actuales padres
            if (node.getWay(i) != null && child != null && contiene(child, x) && contiene(child, y)) {
                return true;
            }
        }

        for (int i = 0; i < m; i++) {
            if (haveSameFather(x, y, node.getWay(i))) {
                return true;
            }
        }
        return false;
    }

    //recursivo
    public static int getLevelRec(Node node, int valueABuscar, int level) {
        if (node == null) return -1;

        for (int i = 0; i < m-1; i++) {
            if (node.getValue(i) != null) {
                if (node.getValue(i) == valueABuscar)
                    return level;
            }
        }

        for (int i = 0; i < m; i++) {
            int result = getLevelRec(node.getWay(i), valueABuscar, level+1);

            if (result != -1)
                return result;
        }

        return -1;
    }

    public static int getLevel(Node node, int valueABuscar) {
        return getLevelRec(node, valueABuscar, 0);
    }

    public static List<Integer> getValuesByLevel(Node node,int level){
        List<Integer> result = new ArrayList<>();
        if (node == null) return result;

        if (level == 0) {
            for (int i = 0; i < node.getValues().length; i++) {
                if (node.getValue(i) != null) {
                    result.add(node.getValue(i));
                }
            }
            return result;
        }

        for (int i = 0; i < m; i++) {
            result.addAll(getValuesByLevel(node.getWay(i), level - 1));
        }
        return result;
    }

    public static int sumaTodos(Node node){
//        int sum=0;
        if (node == null) return 0;
        int sum = Arrays.stream(node.getValues())
                .filter(Objects::nonNull)
                .mapToInt(Integer::intValue)
                .sum();
//        int acum= Arrays.stream(node.getWays())
//                .filter(c -> c.getValues() != null) //esto es si el arreglo existe, no si todos son nulo
//                .mapToInt(Integer::intValue).sum();

        for (int i = 0; i < m; i++) {
            sum += sumaTodos(node.getWay(i));
        }

        return sum;
    }

    public static int countFullNodes(Node node) {
        if (node == null) return 0;

        int count =0;
        if (node.isFull()){count=1;}

        for (int i = 0; i < m; i++) {
            count += countFullNodes(node.getWay(i));
        }
        return count;
    }

    public void deleteNro(int nro) {
        root = delete(root, nro);
    }

    private Node delete(Node node, int nro) {
        if (node == null) {
            return null;
        }

        int cantidadCasillas = node.getValues().length;

        for (int i = 0; i < cantidadCasillas; i++) {
            Integer valor = node.getValue(i);

            if (valor == null || valor != nro) {
                continue;
            }

            // En una hoja, esta condición siempre es falsa.
            if (node.getWay(i) != null || node.getWay(i + 1) != null) {
                return node;
            }

            // Corrés las claves de la derecha y las vías que las acompañan.
            for (int j = i; j < cantidadCasillas - 1; j++) {
                node.setValue(j, node.getValue(j + 1));
                node.setWay(j + 1, node.getWay(j + 2));
            }

            node.setValue(cantidadCasillas - 1, null);
            node.setWay(cantidadCasillas, null);

            if (node.getValue(0) == null) {
                size--; // En tu add(), size aumenta cuando se crea un nodo.
                return null;
            }

            return node;
        }

        // Si no estaba en este nodo, buscás en sus hijos.
        for (int i = 0; i < node.getWays().length; i++) {
            node.setWay(i, delete(node.getWay(i), nro));
        }

        return node;
    }

    public static int depth(Node node) {
        if (node.isLeaf())
            return 1;
        int max = 0;
        for (Node child : node.getWays()) {
            if (child != null)
                max = Math.max(max, depth(child));
        }
        return max + 1;
    }

    public static int nivelConMasClaves(Node node){
        int profundidad= depth(node);
        List<Integer> cantidadValues= new ArrayList<>();
//        int[] niveles = new int[profundidad-1];
        for (int i = 0; i < profundidad; i++) {
            cantidadValues.add(getValuesByLevel(node,i).size());
        }

//        for (int i = 0; i < niveles.length; i++) {
//            niveles[i] = i;
//        }

       int max = cantidadValues.stream().max(Integer::compareTo)
                .orElse(Integer.MIN_VALUE); //como tengo 4 ahora
        // quiero su pos en la lista, eso se hace con indexOf
        //los indices me dicen indirectamente el nivel xd

        int result= cantidadValues.stream().toList().indexOf(max);
        return result;
    }

    public static void main(String[] args) {
//        MWays t = new MWays(3);
        MWays t = new MWays(4);
        //40, 80, 10, 20, 70, 60, 90, 45, 61, 42, 84, 15, 47, 73
//        t.addAll(40, 80, 10, 20, 70, 60, 90, 45, 61, 42, 84, 15, 47, 73);
//        t.addAll(10, 20, 30, 40, 50, 60, 70, 80, 90, 100);
//        t.addAll(40, 80, 10, 20, 70, 60, 90, 45, 61, 42, 84, 15, 47, 73);
        t.addAll(20, 50, 80, 3, 8, 15, 24, 30, 40, 54, 60, 70, 90, 25, 27, 33, 36, 38, 58);

        TNPrintUtil.print(t.root);
//        t.preOrder(t.root);
//        System.out.println(" Avance en clase ");
//        System.out.println(max(t.root)); //partir desde t.root
//        System.out.println(maxv2(t.root));
//        System.out.println(" Participacion ");
//        System.out.println(haveSameFather(10,20,t.root));
//        System.out.println(haveSameFather(10,70,t.root));
//        System.out.println(haveSameFather(84,90,t.root));
//        System.out.println(" Tarea ");
//        System.out.println(sumaTodos(t.root));
//        System.out.println(" ----- ");
//        System.out.println(getValuesByLevel(t.root,2));
//        System.out.println(getValuesByLevel(t.root.getWay(0), 1)); // nivel 1 relativo a ese hijo
//        System.out.println("Cosas aparte");
//        System.out.println(countFullNodes(t.root));
//        System.out.println(getLevel(t.root, 40));
//        System.out.println(getLevel(t.root, 10));
//        System.out.println(getLevel(t.root, 15));
//        System.out.println(getLevel(t.root, 100));
        System.out.println("-------------------");
        t.root = t.delete(t.root, 58);
//        TNPrintUtil.print(t.root);

        System.out.println("-------------------");
        t.root = t.delete(t.root, 33);
//        TNPrintUtil.print(t.root);

        System.out.println("-------------------");
        t.root = t.delete(t.root, 70);
//        TNPrintUtil.print(t.root);
//        System.out.println(getChild(t.root));
//        System.out.println(Arrays.toString(t.root.getChildrenToPrint().toArray()));

        System.out.println(depth(t.root));
        System.out.println(nivelConMasClaves(t.root));
    }
}
