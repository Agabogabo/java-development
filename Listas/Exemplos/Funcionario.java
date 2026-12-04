package Listas.Exemplos;

public class Funcionario {

    private final String nome;
    protected double salarioBase;

    public Funcionario(String nome, double salarioBase) {
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    public String getNome() {
        return nome;
    }

    public double calcularPagamento() {
        return salarioBase;
    }

    @Override
    public String toString() {
        return nome + " | Pagamento: R$ " + calcularPagamento();
    }
}