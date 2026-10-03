package Uma_Abordagem_sobre_Programacao_Java.capituloVI;

import javax.swing.JOptionPane;

public class Parity3 {
    public static void main(String args[]) {
        int loop = 1;
        while (loop == 1) {
            int num = Integer.parseInt(JOptionPane.showInputDialog("Digite um número(Digite 0 para sair): "));
            if (num == 0) {
                loop = 0;
            } else {
                parity(num);
                JOptionPane.showMessageDialog(null, num + " % 2 = " + (num % 2));
            }
        }
    }

    public static void parity(int num) {
        if (num % 2 == 0) {
            JOptionPane.showMessageDialog(null, "Este número é par!");
        } else {
            JOptionPane.showMessageDialog(null, "Esse número é ímpar!");
        }
    }
}