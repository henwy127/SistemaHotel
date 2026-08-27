package model;

import model.Funcionario;

public class Recepcionista extends Funcionario {
    private String turno;

    public Recepcionista(String nome, double salarioBase, String turno) {
        super(nome, salarioBase);
        this.turno = turno;
    }

    @Override
    public double calcularBonus() {
        return salarioBase * 0.15;
    }

    public void atenderHospede() {
        System.out.println(nome + " está atendendo o hóspede.");
    }
}