import dao.Archivo;
import models.Estudiante;

public class Main {

    public static void main() {

        Estudiante est = new Estudiante("Juan", 21);

        Archivo<Estudiante> file = new Archivo<>("student.dat");

        System.out.println(file.save(est));

        Estudiante newEst = file.read();

        if(newEst != null){
            System.out.println(newEst);
        }else{
            System.out.println("Archivo vacío");
        }

    }
}
