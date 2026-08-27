package model.Exercicio15;

import model.Quarto;
import model.Tipo;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {
        Map<Integer, Quarto> quartos = new HashMap<>();

        quartos.put(101, new Quarto(101, Tipo.SIMPLES));
        quartos.put(102, new Quarto(102, Tipo.DUPLO));
        quartos.put(103, new Quarto(103, Tipo.SUITE));
        quartos.put(104, new Quarto(104, Tipo.COBERTURA));
        quartos.put(105, new Quarto(105, Tipo.SUPER_PREMIUM));

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o número do quarto: ");
        int numeroBusca = scanner.nextInt();

        if (quartos.containsKey(numeroBusca)) {
            System.out.println("Quarto encontrado: " + quartos.get(numeroBusca));
        } else {
            System.out.println("Quarto não encontrado.");
        }

        scanner.close();
    }
}