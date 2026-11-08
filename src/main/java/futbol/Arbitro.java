package futbol;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Arbitro extends Persona {
    private Integer aniosExperiencia;
    private String categoria;     // Permite null

    public Arbitro(Integer id, String nombre, String apellido, LocalDate fechaNacimiento, 
                   String nacionalidad, Integer aniosExperiencia, String categoria) {
        super(id, nombre, apellido, fechaNacimiento, nacionalidad);
        this.aniosExperiencia = aniosExperiencia;
        this.categoria = categoria;
    }
}
