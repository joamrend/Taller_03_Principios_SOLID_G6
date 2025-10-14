import java.io.IOException;
import java.time.LocalTime;
// ❌ Clase con múltiples responsabilidades
class Reloj {
    private LocalTime horaActual;
    private LocalTime alarma;
    public Reloj() {
        this.horaActual = LocalTime.now();
    }
    public void mostrarHora() {
        System.out.println("Hora actual: " + horaActual);
    }
    public void configurarAlarma(LocalTime alarma) {
        this.alarma = alarma;
        System.out.println("Alarma configurada para: " + alarma);
        guardarAlarmaEnArchivo(alarma);
    }
    // 👇 Esta función pertenece a otra responsabilidad (persistencia de datos)
    private void guardarAlarmaEnArchivo(LocalTime alarma) {
        try (FileWriter writer = new FileWriter("alarma.txt", true)) {
            writer.write("Alarma configurada para: " + alarma + "\n");
        } catch (IOException e) {
            System.out.println("Error al guardar la alarma");
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Reloj reloj = new Reloj();
        reloj.mostrarHora();
        reloj.configurarAlarma(LocalTime.of(6, 30));
    }
}