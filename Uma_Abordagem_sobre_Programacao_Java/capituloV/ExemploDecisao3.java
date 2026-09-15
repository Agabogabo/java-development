package Uma_Abordagem_sobre_Programacao_Java.capituloV;

public class ExemploDecisao3 {
    public static void main(String args[]) {
        int num = 10;

        switch (num) {
            case 5:
                System.out.println("é cinco.");
                break;
            case 10:
                System.out.println("é dez.");
                System.out.println("Você pode digitar quantos comandos quiser dentro de uma case");
                break;
            case 20:
                System.out.println("é vinte");
        }
    }
}
