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

    // Para DIJKSTRA
    private Double dijPesoAcumulado;
    private String dijAntecesor;
    private int dijLongitud;

    public Vertice(String value) {
        this.value = value;
        this.aristas = new ArrayList<>();
    }

    public boolean existArista(String destino) {
        for (Arista arista : aristas) {
            if (arista.getDestino().getValue().equalsIgnoreCase(destino))
                return true;
        }
        return false;
    }

    public void setValuesDijkstra(Double dijPesoAcumulado, String dijAntecesor, int dijLongitud) {
        this.dijPesoAcumulado = dijPesoAcumulado;
        this.dijAntecesor = dijAntecesor;
        this.dijLongitud = dijLongitud;
    }

    public String getValuesDijkstra() {
        return "["+dijPesoAcumulado+", "+dijAntecesor+"] (" + dijLongitud + ")";
    }
}

