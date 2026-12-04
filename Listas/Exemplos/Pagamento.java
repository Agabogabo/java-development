package Listas.Exemplos;

import java.util.List;

public abstract class Pagamento {
    protected final double valor;

    public Pagamento(double valor) {
        if (valor <= 0)
            throw new IllegalArgumentException("Valor inválido");
        this.valor = valor;
    }

    public final void executar() {
        System.out.println("Iniciando pagamento de R$ " + valor);
        processar();
        System.out.println("Comprovante gerado.\n");
    }

    protected abstract void processar();
}
