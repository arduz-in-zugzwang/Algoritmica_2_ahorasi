package com.bo.upb.algoritmica.graph.la;

import lombok.Getter;
import lombok.Setter;

/**
 * Arista
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@Getter
@Setter
public class Arista {

    private Vertice destino;

    private Double peso;
    private Double pesoAux; //copia del peso original

    private boolean marcado;

    public Arista(Vertice destino, Double peso) {
        this.destino = destino;
        this.peso = peso;
    }

    public boolean esBucle(Vertice origen) {
        return origen == destino;
    }
}
