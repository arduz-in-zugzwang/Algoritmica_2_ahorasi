package futbol;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class Persona {
    private Integer id;
    private String nombre;
    private String apellido;
    private LocalDate fechaNacimiento; // Permite null
    private String nacionalidad;
}
