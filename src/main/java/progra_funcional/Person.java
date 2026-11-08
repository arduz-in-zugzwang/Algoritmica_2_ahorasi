package com.bo.wiki.stream;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * Person
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@Data
@ToString
@AllArgsConstructor
public class Person {

    private String name;

    private int age;

    private List<Travel> travels = new ArrayList<>();

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
