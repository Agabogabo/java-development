package Listas.Exemplos;

public class Multifuncional implements Impressora, Scanner {
    @Override
    public void imprimir(String doc) {
        System.out.println("Imprimindo: " + doc);
    }

    @Override
    public void digitalizar() {
        System.out.println("Digitalizando documento...");
    }

    @Override
    public void verificarStatus() {
        Impressora.super.verificarStatus();
        Scanner.super.verificarStatus();
    }
}
