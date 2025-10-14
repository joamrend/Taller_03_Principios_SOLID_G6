import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalTime;
// ✅ Clase 1: solo gestiona la hora
class Reloj {
    public void mostrarHora() {
        System.out.println("Hora actual: " + LocalTime.now());
    }
}
// ✅ Clase 2: se encarga solo de manejar alarmas
class GestorAlarma {
    private LocalTime alarma;
    private AlarmaLogger logger;
    public GestorAlarma(AlarmaLogger logger) {
        this.logger = logger;
    }
    public void configurarAlarma(LocalTime hora) {
        this.alarma = hora;
        System.out.println("Alarma configurada para: " + hora);
        logger.registrarAlarma(hora);
    }
}
// ✅ Clase 3: se encarga de registrar alarmas (persistencia)
class AlarmaLogger {
    public void registrarAlarma(LocalTime hora) {
        try (FileWriter writer = new FileWriter("alarma.txt", true)) {
            writer.write("Alarma configurada para: " + hora + "\n");
        } catch (IOException e) {
            System.out.println("Error al guardar la alarma");
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Reloj reloj = new Reloj();
        AlarmaLogger logger = new AlarmaLogger();
        GestorAlarma gestor = new GestorAlarma(logger);
        reloj.mostrarHora();
        gestor.configurarAlarma(LocalTime.of(6, 30));
    }