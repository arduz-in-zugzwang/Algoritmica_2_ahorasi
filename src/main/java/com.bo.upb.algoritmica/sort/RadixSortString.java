package com.bo.upb.algoritmica.sort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * RadixSortString
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class RadixSortString {

    public static int maxLength(String[] values) {
        return Arrays.stream(values)
                .mapToInt(String::length)
                .max().orElse(0);
    }
    public static void sort(String[] values) {
        int k = maxLength(values);

        List<String>[] buckets = new ArrayList[27];
        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new ArrayList<>();
        }

        for (int i = k - 1; i > -1; i--) {
            for (int j = 0; j < values.length; j++) {
                int d = i < values[j].length() ? (int) values[j].charAt(i) - 96 : 0;
                System.out.println(" ascii: " + d);
                buckets[d].add(values[j]);
            }

            int c = 0;
            for (List<String> bucket : buckets) {
                for (String cadena : bucket) {
                    values[c] = cadena;
                    c++;
                }
            }

            for (List<String> bucket : buckets) {
                bucket.clear();
            }
        }
    }

    public static void main(String[] args) {
        String[] valuesStr = new String[] {"ab", "a", "b", "ba", "abc"}; // a, b, ab, ba, abc
        //Arrays.sort(valuesStr);
        RadixSortString.sort(valuesStr);
        System.out.println(Arrays.toString(valuesStr));
        int code = (int)'a' - 96;

//        System.out.println();
//        System.out.println((int)'a');
//        System.out.println((int)'z');
//        System.out.println("abc".charAt(0));
    }
}
