package Ejercicio2;

public class MainCuentaBancaria {

    public static void main(String[] args) {

        CuentaBancaria cuenta1 = new CuentaBancaria("12345", "Hugo", 500);

        cuenta1.depositar(200);
        cuenta1.retirar(100);

        System.out.println("Saldo actual: " + cuenta1.consultarSaldo());
    }
}