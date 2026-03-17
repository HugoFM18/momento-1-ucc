package Ejercicio6;

public class MainReservaHotel {

    public static void main(String[] args) {

        ReservaHotel reserva1 = new ReservaHotel("Hugo", "14/06/2026", "19/06/2026", 205);

        reserva1.nuevaReserva();

        reserva1.consultarReserva();

        reserva1.cancelarReserva();
    }
}