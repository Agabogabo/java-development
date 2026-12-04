package Listas.Exemplos;

public class Pix extends Pagamento {
    private final String chave;

    public Pix(double valor, String chave) {
        super(valor);
        this.chave = chave;
    }

    @Override
    protected void processar() {
        System.out.println("Transferência instantânea via Pix para: " + chave);
    }
}
