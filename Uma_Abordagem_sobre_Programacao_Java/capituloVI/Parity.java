package Uma_Abordagem_sobre_Programacao_Java.capituloVI;

import javax.swing.JOptionPane;

public class Parity {
    public static void main(String args[]) {
        int num = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));

        if (num % 2 == 0) {
            JOptionPane.showMessageDialog(null, "Este número é par!");
        } else {
            JOptionPane.showMessageDialog(null, "Esse número é ímpar!");
        }
    }
}
