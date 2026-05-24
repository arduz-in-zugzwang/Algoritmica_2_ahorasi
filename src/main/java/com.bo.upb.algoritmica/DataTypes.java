package com.bo.upb.algoritmica;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DataTypes {

    public static void printInt(int nro) {
        System.out.println(nro);
    }

    public static void printBool(boolean value) {
        System.out.println(value);
    }

    // Proyecto base con maven + lombok  // link de descarga en la descripcion del video
    // JDK 17+  (Java Development Kit)
    // IDE de desarrollo: IntelliJ IDEA
    //      psvm + tab : shortcut para generar metodo main
    //      ctrl + /   : shortcut para comentar y descomentar en intellij idea.
    //      sout + tab : shortcut para generar System.out.println();

    public static void main(String[] args) {
        // primitivos: no tienen metodos, no aceptan null
        // boolean, short, int, long, float, double, char
        int n1 = 7;
        System.out.println(n1);

        // Wrappers: tienen metodos, aceptan valores nulos, sus clases tienen constantes
        // Boolean, Short, Integer, Long, Float, Double, Character
        Integer n2 = 7;
        n2 = Integer.MAX_VALUE; // contante
        System.out.println(n2);

        n2 = Integer.MIN_VALUE;
        printInt(n2);
        n2 = null;
        printInt(n2); // da error


        boolean state = true;
        System.out.println(state);

        Boolean state2 = true;
        state2 = Boolean.TRUE; // contante
        System.out.println(state2);

        state2 = Boolean.FALSE;
        printBool(state2);
        state2 = null;
        printBool(state2); // da error

        // ------------------------------------------------------
        // String: es inmutable, tienen metodos, aceptan valores nulos

        String s = "Hola mundo"; // nuevo string
        s = "Hola mundo!"; // nuevo string
        s = s + " ahora!"; // nuevo string
        s = null;
        //s.setChar() // no existe modificadores
        System.out.println(s);

        // ------------------------------------------------------
        // array: se usa new y se crean con una longitud definida
        // son de longitud fija, por lo tanto no pueden crecer ni decrecer en longitud
        // si un arreglo tiene longitud n, las posiciones de sus casillas van de 0 a n - 1
        // acepta primitivos|wrappers|Otras Clases.
        // los arrays de tipo primitivo tienen valores por defecto, para wrappers o clases sus valores son nulos

        int[] array = new int[5]; // posiciones de 0 a 4
        System.out.println(array); // imprime codigo raro
        System.out.println(Arrays.toString(array)); // Arrays: clase utilitaria con varios metodos de ayuda

        Integer[] arrayWrap = new Integer[5];
        System.out.println(Arrays.toString(arrayWrap));


        array = new int[5];
        array[0] = 1;
        array[4] = 7;
        array[5] = 15; // da error
        System.out.println(array);
        System.out.println(array[3]);
        System.out.println(array[6]); // da error
        System.out.println(Arrays.toString(array));

        // crear arreglos en un sola linea
        int[] arrayPrim = new int[]{1, 2, 3};
        //int[] arrayPrim = {2, 4, 6, 8, 1};
        System.out.println(Arrays.toString(arrayPrim));


        boolean[] arrayBoolP = new boolean[5];
        System.out.println(Arrays.toString(arrayBoolP));

        Boolean[] arrayBoolW = new Boolean[5];
        System.out.println(Arrays.toString(arrayBoolW));

        // ------------------------------------------------------
        // las clases permiten adicionar mas de un constructor (vacio, con todos los argumentos o personlizado)
        // los campos primitivos de una clase se inician con su valor por defecto. (int 0, boolean false, etc)

        Person person = new Person();
        System.out.println(person);

        Person person2 = new Person("Kelly", 20);
        System.out.println(person2);


        Person[] arrayPersons = new Person[3]; // arreglo con 3 elementos nulos
        arrayPersons[1] = new Person("Marcos", 17);
        arrayPersons[2] = person2;
        System.out.println(arrayPersons);
        System.out.println(Arrays.toString(arrayPersons));
        System.out.println(arrayPersons[2]);
        System.out.println(arrayPersons[2].getName());

        arrayPersons[2].setName("Erika");
        System.out.println(arrayPersons[2]);
        //System.out.println(person2);


        Person[] arrayPersons2 = new Person[] {
                new Person("Omar", 17)
                , new Person("Ariana", 15)
        };
        System.out.println(Arrays.toString(arrayPersons2));

        // ------------------------------------------------------
        // List: se usa new, creandose una lista vacia con longitud 0, EN LOS PRIMITIVOA NO SE NECESITA NEW
        // son de longitud variable por lo que pueden crecer y decrecer en longitud facilmente
        // si una lista tiene longitud n, las posiciones de sus elemntos van de 0 a n - 1
        // acepta wrappers|Otras Clases.

        List<Integer> l1 = new ArrayList<>();
        //List<Integer> l1 = new LinkedList<>();
        l1.add(10);
        l1.add(20);
        l1.add(30);
        System.out.println(l1);
        System.out.println(l1.get(2));
        System.out.println(l1.get(5)); // da error
        System.out.println(l1.size());

        l1.set(0, 100);
        l1.set(4, 40); // da error
        System.out.println(l1);


        List<Person> l2 = new ArrayList();
        l2.add(new Person("Bruce", 40));
        l2.add(new Person("Clark", 42));
        l2.add(new Person("Diana", 35));
        System.out.println(l2);
        System.out.println(l2.get(0));
        System.out.println(l2.get(0).getName());
        System.out.println(l2.size());

        l2.set(0, new Person("Barry", 30));
        System.out.println(l2.get(0));
        l2.get(2).setName("Kara");
        System.out.println(l2.get(2));

        // cosas que no se deben hacer
        // List<int> list = new ArrayList<>(); // NO es posible, genera error
        // List<Arrays> list = new ArrayList<>(); // no es correcto ya que no aporta valor

        // ------------------------------------------------------

        // Arrays.asList crea una lista inmutable, es decir que tu tamaño no podra ser modificado
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5); // lista con tamaño fijo
        //list.remove(0); // NO es posible // da error
        //list.add(10); // NO es posible // da error
        list.set(0, 100); // es posible
        System.out.println(list);

        // List.of crea una lista inmutable
        list = List.of(6, 7, 8); // java 9+
        //list.add(9); // NO es posible // da error
        System.out.println(list);

        list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5)); // lista con tamaño dinamico
        //list = new ArrayList<>(List.of(1, 2, 3, 4, 5)); // lista con tamaño dinamico
        list.remove(0); // es posible
        list.add(3, 10); // es posible
        list.set(0, 200); // es posible
        System.out.println(list);
    }
}
