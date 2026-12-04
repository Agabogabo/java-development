package Listas.Exemplos;

public class Gerente extends Funcionario {
    private final double bonus;

    public Gerente(String nome, double salarioBase, double bonus) {
        super(nome, salarioBase);
        this.bonus = bonus;
    }

    @Override
    public double calcularPagamento() {
        return super.calcularPagamento() + this.bonus;
    }
}
