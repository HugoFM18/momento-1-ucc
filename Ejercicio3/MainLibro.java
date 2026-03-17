package Ejercicio3;

public class MainLibro {

    public static void main(String[] args) {

        Libro libro1 = new Libro("Java Básico", "Juan Pérez", "123456", 250);

        libro1.prestar();
        System.out.println("Disponible: " + libro1.estaDisponible());

        libro1.devolver();
        System.out.println("Disponible: " + libro1.estaDisponible());
    }
}