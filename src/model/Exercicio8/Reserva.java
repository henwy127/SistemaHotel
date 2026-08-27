package model.Exercicio8;

public class Reserva {
    public void fazerReserva(String nomeHospede) {
        System.out.println("Reserva feita para: " + nomeHospede);
    }

    public void fazerReserva(String nomeHospede, int quantidadeDias) {
        System.out.println("Reserva feita para: " + nomeHospede +
                " por " + quantidadeDias + " dias.");
    }

    public void fazerReserva(String nomeHospede, int quantidadeDias, boolean cafeDaManha) {
        System.out.println("Reserva feita para: " + nomeHospede +
                " por " + quantidadeDias + " dias. Café da manhã: " + cafeDaManha);
    }
}