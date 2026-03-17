package Ejercicio5;

public class MainPerfume {
    
    public static void main(String[] args) {

        Perfume perfume1 = new Perfume("One Million", "Paco Rabanne", 100, 300);

        perfume1.aplicarPerfume(10);

        System.out.println("Cantidad restante: " + perfume1.consultarCantidadRestante());

        perfume1.ajustarPrecio(280);

        System.out.println("Precio actualizado: " + perfume1.precio);
    }
}
