package Uma_Abordagem_sobre_Programacao_Java.capituloV;

public class ExemploDecisao2 {
    public static void main(String args[]) {
        String nome = "Gabriel";
        int idade = 8;

        if (idade < 10) {
            System.out.println(nome + " é uma criança.");
        } else if (idade < 18) {
            System.out.println(nome + " é um adolescente.");
        } else if (idade < 21) {
            System.out.println(nome + " é um jovem adulto.");
        } else {
            System.out.println(nome + " é um adulto.");
        }
    }
}
