package com.bo.upb.algoritmica.sort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RadixSort {
    public static int max(int[] values) { //throws Exception {
        int max = Integer.MIN_VALUE;
        for (int value : values) {
            if (value > max)
                max = value;
        }
        return max;
//        return Arrays.stream(values).max() // map, filter
//                .orElseThrow(() -> new Exception("No se encontro ningun valor"));
    }

    public static int countDigits(int nro) {
        int length = 0;
        while (nro > 0) {
            nro = nro / 10;
            length++;
        }
        return length;
    }

    public static void sort(int[] values) { //values es arreglo de numeros original
        int k = (int)Math.log10(max(values)) + 1; //gracias al (int) devuelve el valor entero
///en cada casilla (arreglo)del bucket tengo una lista
        List<Integer>[] buckets = new ArrayList[10];
        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new ArrayList<>();
        }

        int divisor = 1;
        for (int i = 0; i < k; i++) {
            for (int value : values) {
                int d = (value / divisor) % 10;
                buckets[d].add(value); //agrego a los buckets, buckets[d] es una lista
                //si yo hago buckets[d]=value esta mal porque son tipos de dato diferente, por eso se hace como está arriba
            }
//posiciones, una forma de usar for o sea la normal
// devolver un elemento de forma directa: ATAJO iter, o sea con los :
            int c = 0;
            for (List<Integer> bucket : buckets) {
                //for (int j = 0; j < buckets.length; j++) {
                for (Integer value : bucket) {
                    values[c] = value;
                    c++;
                }
            }

            divisor *= 10;
            for (List<Integer> bucket : buckets) {
                bucket.clear();
            }
        }
    }
    public static int[] getNegativos(int[] values){
        int cantNeg=0;
        for (int nro : values) {
            if (nro<0)
                cantNeg++;
        }
        int[] valuesNeg = new int[cantNeg];
        int i=0;
        for (int value : values) {
            if (value<0){
                valuesNeg[i]= value * (-1);
                i++;
            }
        }
        return valuesNeg;
    }
    public static void sortNeg(int[] values){
        int[] valuesNeg = getNegativos(values);
        //System.out.println(Arrays.toString(values));
        int[] valuesPos= Arrays.stream(values)
                .filter(o -> o > -1)  //un for con una condicion
                .toArray();
        //System.out.println(Arrays.toString(valuesPos));

        sort(valuesNeg);
        sort(valuesPos);
        //valuesNeg= Arrays.stream(valuesNeg).map(nro -> nro*-1).toArray();
        //System.out.println(Arrays.toString(valuesNeg));
        int j=0;
        for (int i = valuesNeg.length; i > 0; i--) {
            values[j] = valuesNeg[i-1]*-1;
            j++;
        }
        for (int nro : valuesPos) {
            values[j] = nro;
            j++;
        }
    }

    public static void main(String[] args) {
        int[] values = {8920, -56, -5221, 635, 6, 10, 8691, 457, 26};
        //RadixSort.sort(values);
        RadixSort.sortNeg(values);
        System.out.println(Arrays.toString(values));
    }
}
