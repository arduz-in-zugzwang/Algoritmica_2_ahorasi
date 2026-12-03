package com.bo.upb.algoritmica.progdinamic.mcm;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Matriz
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@AllArgsConstructor
@Data
public class Matriz {
    private String name;
    private int rows; //cantidad filas
    private int columns; //columnas
}
