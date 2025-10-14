/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.joamrend.java_practice;

// ✅ Abstracción general
abstract class Mesa {
    public abstract double calcularPrecio();
}


// ✅ Clases concretas que extienden la funcionalidad
class MesaMadera extends Mesa {
    @Override
    public double calcularPrecio() {
        return 100.0;
    }
}
class MesaVidrio extends Mesa {
    @Override
    public double calcularPrecio() {
        return 150.0;
    }
}
class MesaMetal extends Mesa {
    @Override
    public double calcularPrecio() {
        return 200.0;
    }
}
// ✅ Clase de alto nivel que usa polimorfismo (no cambia aunque haya nuevos tipos)
class CalculadorPrecioMesa {
    public double obtenerPrecio(Mesa mesa) {
        return mesa.calcularPrecio();
    }
}
public class Main {
    public static void main(String[] args) {
        CalculadorPrecioMesa calculador = new CalculadorPrecioMesa();
        Mesa madera = new MesaMadera();
        Mesa vidrio = new MesaVidrio();
        Mesa metal = new MesaMetal();
        System.out.println("Precio mesa de madera: " + calculador.obtenerPrecio(madera));
        System.out.println("Precio mesa de vidrio: " + calculador.obtenerPrecio(vidrio));
        System.out.println("Precio mesa de metal: " + calculador.obtenerPrecio(metal));
    }
}