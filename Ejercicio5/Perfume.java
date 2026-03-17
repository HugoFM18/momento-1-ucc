package Ejercicio5;

public class Perfume {
    
    String nombre;
    String marca;
    double capacidad;
    double precio;

    public Perfume(String nombre, String marca, double capacidad, double precio) {
        this.nombre = nombre;
        this.marca = marca;
        this.capacidad = capacidad;
        this.precio = precio;
    }

    public void aplicarPerfume(double cantidad) {
        if (cantidad <= capacidad) {
            capacidad -= cantidad;
        } else {
            System.out.println("No queda suficiente perfume");
        }
    }

    public double consultarCantidadRestante() {
        return capacidad;
    }

    public void ajustarPrecio(double nuevoPrecio) {
        precio = nuevoPrecio;
    }
}
