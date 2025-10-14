class CarreraIngenieria {
    public void mostrarInformacion() {
        System.out.println("Carrera: Ingeniería en Sistemas");
        System.out.println("Duración: 5 años");
    }
}
// Clase de alto nivel que depende directamente de una clase concreta ❌
class SistemaInscripcion {
    private CarreraIngenieria carrera;
    public SistemaInscripcion() {
        this.carrera = new CarreraIngenieria();
    }
    public void inscribirEstudiante() {
        System.out.println("Iniciando proceso de inscripción...");
        carrera.mostrarInformacion();
    }
}
public class Main {
    public static void main(String[] args) {
        SistemaInscripcion sistema = new SistemaInscripcion();
        sistema.inscribirEstudiante();
    }
}