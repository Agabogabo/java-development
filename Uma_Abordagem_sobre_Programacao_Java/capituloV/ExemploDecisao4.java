package Uma_Abordagem_sobre_Programacao_Java.capituloV;

public class ExemploDecisao4 {
    public static void main(String args[]) {
        char letra = 'x';

        switch (letra) {
            case 'u':
                System.out.println("leta u.");
                break;
            case 'y':
                System.out.println("leta y.");
                break;
            case 'w':
                System.out.println("leta w.");
                break;
            default:
                System.out.println("Não foram selecionadas 'u', 'y' ou 'w'.");
        }
    }
}
