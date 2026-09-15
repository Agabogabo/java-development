package Uma_Abordagem_sobre_Programacao_Java.capituloV;

public class ExercicioDecisao5 {
    public static void main(String args[]) {
        int nota = 7;

        if (nota < 3) {
            System.out.println("Irregular");
        } else if (nota < 6) {
            System.out.println("Regular");
        } else if (nota < 9) {
            System.out.println("Bom");
        } else {
            System.out.println("Muito bom");
        }
    }
}
