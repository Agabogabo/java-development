package Listas.Exemplos;

public class CartaoCredito extends Pagamento {
    private final int parcelas;

    public CartaoCredito(double valor, int parcelas) {
        super(valor);
        this.parcelas = parcelas;
    }

    @Override
    protected void processar() {
        System.out.println("Cobrando no cartão em " + parcelas + "x.");
    }
}
