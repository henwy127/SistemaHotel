package model.Exercicio12;

import model.Quarto;

import java.util.ArrayList;
import java.util.List;

public class Exercicio12 {
    public static void main(String[] args) {
        List<Quarto> quartos = new ArrayList<>();

        quartos.add(new Quarto(101, 150.0));
        quartos.add(new Quarto(102, 200.0));
        quartos.add(new Quarto(103, 180.0));
        quartos.add(new Quarto(104, 220.0));
        quartos.add(new Quarto(105, 250.0));

        double soma = 0;

        for (Quarto quarto : quartos) {
            soma += quarto.getValorDiaria();
        }

        double media = soma / quartos.size();

        System.out.println("Média das diárias: R$ " + media);
    }

}
