interface Volador {
    void volar();
}

interface Nadador {
    void nadar();
}

interface Corredor {
    void correr();
}

class Perro implements Nadador, Corredor {
    public void nadar() { System.out.println("Nadando"); }
    public void correr() { System.out.println("Corriendo"); }
}

class Aguila implements Volador, Corredor {
    public void volar() { System.out.println("Volando"); }
    public void correr() { System.out.println("Corriendo"); }
}