package com.bo.upb.algoritmica.progdinamic;

import java.util.ArrayList;
import java.util.List;

public class PorTresMasCinco {

    public static boolean porTresMasCinco(int value) {
        return porTresMasCincoRec(1, value);
    }

    public static boolean porTresMasCincoRec(int actual, int value) {
        if (actual == value)
            return true;
        if (actual > value)
            return false;

        return porTresMasCincoRec(actual * 3, value)
                || porTresMasCincoRec(actual + 5, value);
    }

    //orden invertido
//    public static boolean tarea(int value){
//        return tareaRec(1, value, value + " ");
//    }
//
//    public static boolean tareaRec(int actual, int value, String path){
//        if (value == actual) {
//            System.out.println(path);
//            return true;
//        }
//        if (value <= 0 ) {
//            return false;
//        }
//
//        if (value % 3 != 0) return tareaRec(actual, value-5, path + (value-5) + " ");
//
//        return tareaRec(actual, value/3, path+ (value/3) + " ") ||
//                tareaRec(actual, value-5, path+ (value-5)  + " ");
//    }

    public static List<String> tarea(int value){
        return tareaRec(1,value,value+ " ");
    }

    public static List<String> tareaRec(int actual, int value, String path){
        if (value == actual) {
            List<String> resultado = new ArrayList<>();
            resultado.add(path.trim());
            return resultado;
        }
        if (value <= 0)
            return new ArrayList<>();

        List<String> nuevo= new ArrayList<>();
        if (value % 3 == 0) {
            nuevo.addAll(tareaRec(actual, value/3, path+ " "+(value/3) + " "));
        }
        nuevo.addAll(tareaRec(actual, value -5,path+ " "+(value-5)  + " "));

        return nuevo;
    }

    public static void main(String[] args) {
//        System.out.println(porTresMasCinco(21));
//        System.out.println(porTresMasCinco(22));

        System.out.println(tarea(18));
        System.out.println(tarea(21));
        System.out.println(tarea(22));
    }
}

