package model.Exercicio21;

import model.Quarto;
import model.Tipo;
import utils.ComparadorPorNumero;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Exercicio21 {
    public static void main(String[] args) {
        List<Quarto> quartos = new ArrayList<>();

        quartos.add(new Quarto(105, Tipo.SUITE));
        quartos.add(new Quarto(101, Tipo.SIMPLES));
        quartos.add(new Quarto(103, Tipo.DUPLO));

        Collections.sort(quartos, new ComparadorPorNumero());

        for (Quarto quarto : quartos) {
            System.out.println(quarto);
        }
    }
}
