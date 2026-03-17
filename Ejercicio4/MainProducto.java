package Ejercicio4;

public class MainProducto {

    public static void main(String[] args) {

        Producto producto1 = new Producto("Mouse", "M001", 50, 25);

        producto1.añadirStock(10);
        producto1.reducirStock(5);

        System.out.println("Valor total inventario: " + producto1.calcularValorInventario());
    }
}