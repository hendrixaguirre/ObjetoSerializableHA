package models;

import lombok.*;

import java.io.Serializable;

/**
 * Clase: Estudiante
 */
@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Estudiante implements Serializable {

    private String nombre;
    private int edad;
}
