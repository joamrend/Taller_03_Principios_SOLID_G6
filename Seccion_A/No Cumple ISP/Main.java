interface Animal {
    void volar();
    void nadar();
    void correr();
}

class Perro implements Animal {
    public void volar() { throw new UnsupportedOperationException(); }
    public void nadar() { System.out.println("Nadando"); }
    public void correr() { System.out.println("Corriendo"); }
}