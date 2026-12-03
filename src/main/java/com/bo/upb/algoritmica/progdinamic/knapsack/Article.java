package com.bo.upb.algoritmica.progdinamic.knapsack;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Article
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@AllArgsConstructor
@Getter
@Setter
public class Article {

    private String nombre;
    private int beneficio;
    private int espacio;

    @Override
    public String toString() {
        return "Article{" +
                "nombre='" + nombre + '\'' +
                ", beneficio=" + beneficio +
                ", espacio=" + espacio +
                '}';
    }
}
