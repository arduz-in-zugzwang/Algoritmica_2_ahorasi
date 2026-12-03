package basquet;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

enum Posicion { BASE, ESCOLTA, ALERO, ALA_PIVOT, PIVOT }
enum Lanzamiento { DERECHA, IZQUIERDA }
enum TipoFalta { PERSONAL, TECNICA, ANTIDEPORTIVA }

@Data @NoArgsConstructor @AllArgsConstructor
class Jugador {
    private Integer id;
    private String nombre;
    private String apellido;
    private LocalDate fechaNacimiento; // puede ser null
    private String nacionalidad;
    private Integer dorsal;            // puede ser null
    private Posicion posicion;
    private Lanzamiento lanzamiento;   // puede ser null
}

@Data @NoArgsConstructor @AllArgsConstructor
class Equipo {
    private Integer id;
    private String nombre;
    private String ciudad; // puede ser null
    private List<Jugador> plantilla;
}

@Data @NoArgsConstructor @AllArgsConstructor
class Arbitro {
    private Integer id;
    private String nombre;
    private String apellido;
}

@Data @NoArgsConstructor @AllArgsConstructor
class Canasta {
    private Integer id;
    private Jugador autor;   // nunca null en este dataset
    private Integer minuto;
    private Integer valor;   // 1 (tiro libre), 2 o 3 puntos
}

@Data @NoArgsConstructor @AllArgsConstructor
class Falta {
    private Integer id;
    private Jugador jugador; // puede ser null → falta técnica de banco
    private Equipo equipo;   // el equipo al que se le carga la falta SIEMPRE está, sea de jugador o de banco
    private Integer minuto;
    private TipoFalta tipo;
}

@Data @NoArgsConstructor @AllArgsConstructor
class Partido {
    private Integer id;
    private Equipo equipoLocal;
    private Equipo equipoVisitante;
    private Arbitro arbitro;         // puede ser null (partido sin asignar)
    private LocalDateTime fecha;
    private List<Jugador> quintetoLocal;
    private List<Jugador> quintetoVisitante;
    private List<Canasta> canastas;
    private List<Falta> faltas;
    private Boolean jugado;          // puede ser null
}

@Data @NoArgsConstructor @AllArgsConstructor
class Liga {
    private Integer id;
    private String nombre;
    private Integer temporada;
    private List<Equipo> equipos;
    private List<Partido> partidos;
}