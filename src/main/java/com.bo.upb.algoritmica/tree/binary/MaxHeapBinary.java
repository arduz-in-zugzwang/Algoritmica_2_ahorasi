package com.bo.upb.algoritmica.tree.binary;
//ESTO ES SOLO ARRAYS
import com.bo.upb.algoritmica.tree.binary.print.TBPrint;
import com.bo.upb.algoritmica.tree.binary.print.TBPrintUtil;
import lombok.Getter;
import lombok.Setter;

import java.util.Arrays;

/**
 * AVLTree
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class MaxHeapBinary {
    private int[] values = new int[1000000];

    @Getter
    private int size;

    public MaxHeapBinary() {
        size = 0;
    }

    private static void swap(int[] values, int i, int j) {
        int aux = values[i];
        values[i] = values[j];
        values[j] = aux;
    }

    public void addAll(int ...values){
        for (int value : values) {
            add(value);
        }
    }

    public void add(int value){
        this.values[size]= value; //para hacer referencia a esta clase y al valor que yo quiero
        int i= size;
        while (i>0){ // porque yo no quiero preguntar por el primer valor, el primer valor esta e la posicion 0
            int p= (i-1)/2; //obtener posicion padre
            if (values[i] > values[p]){
                swap(values, i, p);
                i=p; //incrementa el size
            } else {
                break;
            }
        }
        size++;
    }

    public void delete(){
        int i=0;
        swap(values, i, size-1);
        size--;
        while (i < size){
            int hi= i*2+1;
            int hd= i*2+2;
            int mayor=i;
            if (values[hi]> values[i]){
                swap(values, hi, i);
                i=hi;
            } else if (values[hd]> values[i]){
                swap(values, hd, i);
                i=hd;
            } else {break;}
        }
    }
    //para eliminar solo puedo borrar la raiz y el ultimo elemento me hago swap
    // pero el ultimo valor se borra asi size--

    public void print(){
        int[] real=Arrays.copyOfRange(this.values,0, size);
        System.out.println(Arrays.toString(real));
    }

    public static void main(String[] args) {
        MaxHeapBinary t = new MaxHeapBinary();
        t.addAll(4, 19, 7, 10, 16, 20, 8, 9, 13, 40);
        t.print();
        t.delete();
        t.print();
    }

}
