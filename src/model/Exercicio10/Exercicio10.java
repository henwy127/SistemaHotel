package model.Exercicio10;

import model.Quarto;

import java.util.ArrayList;
import java.util.List;

public class Exercicio10 {
    public static void main(String[] args){
        List<Quarto> quartos = new ArrayList<>();

        quartos.add(new Quarto(101));
        quartos.add(new Quarto(102));
        quartos.add(new Quarto(103));
        quartos.add(new Quarto(104));
        quartos.add(new Quarto(105));

        for (Quarto quarto : quartos) {
            System.out.println(quarto);
        }
    }
}
