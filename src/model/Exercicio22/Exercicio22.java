package model.Exercicio22;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import model.Quarto;
import utils.ComparadorPorPreco;

public class Exercicio22 {
    public static void main(String[] args) {
        List<Quarto> quartos = new ArrayList<>();

        quartos.add(new Quarto(105, 150.00));
        quartos.add(new Quarto(101, 250.00));
        quartos.add(new Quarto(103, 300.00));

        Collections.sort(quartos, new ComparadorPorPreco());

        for (Quarto quarto : quartos) {
            System.out.println(quarto);
        }
    }
}
