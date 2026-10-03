package Uma_Abordagem_sobre_Programacao_Java.capituloVI;

import javax.swing.JOptionPane;

public class Parity4 {
    public static void main(String args[]) {
        int loop = 1;
        while (loop == 1) {
            int num = Integer.parseInt(JOptionPane.showInputDialog("Digite um número(Digite 0 para sair): "));
            if (num == 0) {
                loop = 0;
            } else {
                boolean ehPar = parity(num);
                if (ehPar == true) {
                    JOptionPane.showMessageDialog(null, "Este número é par!");
                } else {
                    JOptionPane.showMessageDialog(null, "Esse número é ímpar!");
                }
                JOptionPane.showMessageDialog(null, num + " % 2 = " + (num % 2));
            }
        }
    }

    public static boolean parity(int num) {
        if (num % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }
}
