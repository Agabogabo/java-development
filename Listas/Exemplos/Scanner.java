package Listas.Exemplos;

interface Scanner {
    void digitalizar();

    default void verificarStatus() {
        System.out.println("Status do Scanner: Pronto.");
    }
}
