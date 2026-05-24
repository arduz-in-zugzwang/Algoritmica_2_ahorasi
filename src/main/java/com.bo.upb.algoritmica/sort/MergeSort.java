package com.bo.upb.algoritmica.sort;

import java.util.Arrays;
import java.util.List;

public class MergeSort {

    public static void sort(int[] values){
       // System.out.println(Arrays.toString(values));
        if (values.length == 1)
            return;

        int m = values.length /2; //solo la parte entera
        //subarreglos
        int[] left=Arrays.copyOfRange(values, 0,m); //0 a m es desde donde hasta donde
        int[] right=Arrays.copyOfRange(values, m,values.length);
//        System.out.println(Arrays.toString(left)); ///para saber que está imprimiendo
//        System.out.println(Arrays.toString(right));
        sort(left);
        sort(right);
        int l=0;
        int r=0;
        for (int i = 0; i < values.length; i++) {
            if (l< left.length && r< right.length){
                if(left[l]< right[r]){
                    values[i]=left[l];
                    l++;
                }else {
                    values[i]=right[r];
                    r++;
                }
            }else if (l== left.length){ //cuando left finalizó
                values[i]=right[r];
                r++;
            }else {
                values[i]= left[l];
                l++;
            }
        }
    }
    public static void main() {
        int[] values = {4, 3, 8, 1, 5};
//        List<Integer> list= Arrays.asList(4, 3, 8, 1, 5, 7, 2, 9, 6);
//        list.subList(list.toArray().length, list.toArray().length/2);
        MergeSort.sort(values);
        System.out.println(Arrays.toString(values));
    }
}
