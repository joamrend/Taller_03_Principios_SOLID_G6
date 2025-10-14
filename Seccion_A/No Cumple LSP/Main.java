class Dispositivo {
    public void encender() {
        System.out.println("Dispositivo encendido");
    }
    
    public void apagar() {
        System.out.println("Dispositivo apagado");
    }
}

class Telefono extends Dispositivo {
    @Override
    public void apagar() {
        // VIOLACIÓN: No realmente apaga, solo pone en modo suspensión
        System.out.println("Teléfono en modo suspensión");
        // No llama a super.apagar()
    }
}

class Controlador {
    public void gestionarDispositivo(Dispositivo dispositivo) {
        dispositivo.encender();
        dispositivo.apagar(); // Espera que se apague completamente
        // Pero con Telefono solo entra en suspensión
    }
}