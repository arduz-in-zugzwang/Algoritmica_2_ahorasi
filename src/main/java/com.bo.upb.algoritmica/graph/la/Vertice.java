package com.bo.upb.algoritmica.graph.la;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * Vertice
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@Getter
@Setter
@ToString
public class Vertice {

    private String value;

    private boolean marcado;

    private List<Arista> aristas;
    //algoritmo dijsktra
    private Double dijksPesoAcumulado;
    private Vertice dijksAntecesor;
    private int longitud;

    public Vertice(String value) {
        this.value = value;
        aristas = new ArrayList<>();
    }

    public void setDataDijkstra(Double dijksPesoAcumulado, Vertice dijksAntecesor, int longitud){
        this.dijksPesoAcumulado= dijksPesoAcumulado;
        this.dijksAntecesor= dijksAntecesor;
        this.longitud= longitud;
    }
}
