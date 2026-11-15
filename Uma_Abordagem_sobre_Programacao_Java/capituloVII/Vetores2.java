package Uma_Abordagem_sobre_Programacao_Java.capituloVII;

import javax.swing.JOptionPane;

public class Vetores2 {
    public static void main(String args[]) {
        int[] idades = new int[6];
        String[] respostas = { "SIM", "sim" };
        for (int i = 0; i < 6; i++) {
            idades[i] = Integer.parseInt((JOptionPane.showInputDialog("Digite as idades")));
            if (1 != 5) {
                String pergunta = JOptionPane.showInputDialog("Deseja continuar?");
                if (!(pergunta.equals(respostas[0]) || pergunta.equals(respostas[1]))) {
                    break;
                }
            }
        }
        System.out.println("Exibindo os resultados: ");
        for (int i = 0; i < idades.length; i++) {
            int posicao = i + 1;
            System.out.println(posicao + "º idade --> " + idades[i]);
        }
    }
}
