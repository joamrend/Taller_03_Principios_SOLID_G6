interface Carrera {
    void mostrarInformacion();
}
// Clases de bajo nivel que implementan la abstracción
class CarreraIngenieria implements Carrera {
    public void mostrarInformacion() {
        System.out.println("Carrera: Ingeniería en Sistemas");
        System.out.println("Duración: 5 años");
    }
}
class CarreraMedicina implements Carrera {
    public void mostrarInformacion() {
        System.out.println("Carrera: Medicina");
        System.out.println("Duración: 6 años");
    }
}
// Clase de alto nivel que depende de la abstracción ✅
class SistInscripcion {
    private Carrera carrera;
    // Inyección de dependencia por constructor
    public SistInscripcion(Carrera carrera) {
        this.carrera = carrera;
    }
    public void inscribirEstudiante() {
        System.out.println("Iniciando proceso de inscripción...");
        carrera.mostrarInformacion();
    }
}

public class Main {
    public static void main(String[] args) {
        Carrera ingenieria = new CarreraIngenieria();
        Carrera medicina = new CarreraMedicina();
        SistInscripcion sistema1 = new SistInscripcion (ingenieria);
     	  SistInscripcion sistema2 = new SistInscripcion(medicina);

        sistema1.inscribirEstudiante();
        sistema2.inscribirEstudiante();
    }
}