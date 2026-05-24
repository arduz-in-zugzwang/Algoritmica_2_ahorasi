package com.bo.upb.algoritmica;

import java.util.Arrays;

public class ParameterClass {

    public static void passValuePrim(int nro) {
        nro++;
        System.out.println("passValuePrim: nro " + nro);
    }

    public static void passValueWrapper(Integer nro) {
        nro = nro + 2;
        //nro += 2;
        System.out.println("passValueWrapper: nro " + nro);
    }

    public static void passValueString(String s) {
        s = s + " nuevo";
        //s += " nuevo";
        System.out.println("passValueString: " + s);
    }

    public static void passValueArrayInt(int[] values) {
        values[0] = 150;
        //values = new int[]{4, 5, 6};
        System.out.println("passValueArrayInt: " + Arrays.toString(values));
    }

    public static void passValueArrayBool(Boolean[] values) {
        System.out.println(values[2]);
        values[2] = true;

        Boolean[] values2 = new Boolean[5];
        values = values2;
        System.out.println("passValueArrayBool: " + Arrays.toString(values));
    }

    public static void passValueObject(Person person) {
        person.setName("Albertano");

        person = new Person("Don Nacho", 45);
        //person.setAge(47);
        System.out.println("passValueObject: " + person);
    }

    public static void passValueArrayObject(Person[] persons) {
        persons[0].setName("Mike Ross");

        persons = new Person[5];
        persons[0] = new Person("Jessica Pearson", 45);
        System.out.println("passValueObject: " + Arrays.toString(persons));
    }

    public static void main(String[] args) {
        int nro = 1;
        System.out.println(nro);
        passValuePrim(nro);
        System.out.println(nro);

        Integer nro2 = 100;
        System.out.println(nro2);
        passValueWrapper(nro2);
        System.out.println(nro2);

        String s = "Hola mundo!";
        System.out.println(s);
        passValueString(s);
        System.out.println(s);

        System.out.println();
        int[] numbers = new int[]{1, 2, 3};
        System.out.println(Arrays.toString(numbers));
        passValueArrayInt(numbers);
        System.out.println(Arrays.toString(numbers));

        Boolean[] booleans = new Boolean[4];
        System.out.println(Arrays.toString(booleans));
        passValueArrayBool(booleans);
        System.out.println(Arrays.toString(booleans));

        Person person = new Person("Vitor", 30);
        System.out.println(person);
        passValueObject(person);
        System.out.println(person);

        Person[] arrayPersons = new Person[] {
                new Person("Harvey Specter", 35)
                , new Person("Louis Litt", 40)
        };
        System.out.println(Arrays.toString(arrayPersons));
        passValueArrayObject(arrayPersons);
        System.out.println(Arrays.toString(arrayPersons));
    }
}
