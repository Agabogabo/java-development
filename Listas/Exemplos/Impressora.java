package Listas.Exemplos;

interface Impressora {
    void imprimir(String doc);

    default void verificarStatus() {
        System.out.println("Status da Impressora: Pronta.");
    }

    static String vesaoProtocolo() {
        return "IPP-2.0";
    }
}
