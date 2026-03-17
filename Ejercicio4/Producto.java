package Ejercicio4;
public class Producto {

    String nombre;
    String codigo;
    int cantidadStock;
    double precio;

    public Producto(String nombre, String codigo, int cantidadStock, double precio) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.cantidadStock = cantidadStock;
        this.precio = precio;
    }

    public void añadirStock(int cantidad) {
        cantidadStock += cantidad;
    }

    public void reducirStock(int cantidad) {
        if (cantidad <= cantidadStock) {
            cantidadStock -= cantidad;
        } else {
            System.out.println("No hay suficiente stock");
        }
    }

    public double calcularValorInventario() {
        return cantidadStock * precio;
    }
}
