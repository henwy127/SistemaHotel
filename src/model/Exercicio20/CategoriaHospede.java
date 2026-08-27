package model.Exercicio20;

public enum CategoriaHospede {
    NORMAL(1),
    VIP(0.85),
    PREMIUM(0.55);

    private double percentualDesconto;

    CategoriaHospede(double percentualDesconto) {
        this.percentualDesconto = percentualDesconto;
    }

    public double getPercentualDesconto() {
        return percentualDesconto;
    }
}
