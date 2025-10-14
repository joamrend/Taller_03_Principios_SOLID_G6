interface Dispositivo {
    void encender();
    void apagar();
}

class Bombilla implements Dispositivo {
    public void encender() {
        System.out.println("Bombilla encendida");
    }
    
    public void apagar() {
        System.out.println("Bombilla apagada - sin energía");
    }
}

class Telefono implements Dispositivo {
    public void encender() {
        System.out.println("Teléfono encendido");
    }
    
    public void apagar() {
        System.out.println("Teléfono completamente apagado");
    }
    
    // Método específico para suspensión
    public void suspender() {
        System.out.println("Teléfono en modo suspensión");
    }
}

class Controlador {
    public void gestionarDispositivo(Dispositivo dispositivo) {
        dispositivo.encender();
        dispositivo.apagar(); // Ahora siempre se apaga completamente
    }
}