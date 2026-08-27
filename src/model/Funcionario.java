package model;

import model.Funcionario;

public class Funcionario {
    protected String nome;
    protected double salarioBase;

    public Funcionario(String nome, double salarioBase) {
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Salário base: " + salarioBase);
    }

    public double calcularBonus() {
        return salarioBase * 0.1;
    }
}
