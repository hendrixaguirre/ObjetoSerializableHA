import dao.Archivo;
import models.Estudiante;

import java.util.ArrayList;

public class Main {

    public static void main() {
        Archivo<ArrayList<Estudiante>> file = new Archivo<>("students.dat");

        ArrayList<Estudiante> estudiantes = file.read();

        if (estudiantes == null) {
            estudiantes = new ArrayList<>();
        }

        estudiantes.add(new Estudiante("Juan", 21));
        estudiantes.add(new Estudiante("Maria", 19));
        estudiantes.add(new Estudiante("Carlos", 22));

        System.out.println(file.save(estudiantes));

        ArrayList<Estudiante> listaGuardada = file.read();

        if (listaGuardada != null && !listaGuardada.isEmpty()) {
            for (Estudiante est : listaGuardada) {
                System.out.println(est);
            }
        } else {
            System.out.println("No hay estudiantes registrados");
        }
    }
}
