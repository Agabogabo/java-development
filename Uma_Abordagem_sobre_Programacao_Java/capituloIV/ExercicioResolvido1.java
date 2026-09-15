package Uma_Abordagem_sobre_Programacao_Java.capituloIV;

public class ExercicioResolvido1 {
    public static void main(String args[]) {
        int soma = 0;
        int contador = 0;
        int media = 0;

        /*
         * Versão com while
         * while (contador < 10) {
         * contador++;
         * soma = soma + contador;
         * System.out.println("Laço: " + contador + "  Soma: " + soma);
         * }
         */

        /*
         * Versão com do while
         * do {
         * contador++;
         * soma = soma + contador;
         * System.out.println("Laço: " + contador + "  Soma: " + soma);
         * } while (contador < 10);
         */

        // Versão com for

        for (int i = 0; i < 10; i++) {
            contador++;
            soma = soma + contador;
            System.out.println("Laço: " + contador + "  Soma: " + soma);
        }

        media = soma / contador;

        System.out.println("Soma dos 10 primeiros números: " + soma);
        System.out.println("Média dos 10 primeiros números: " + media);
    }
}
