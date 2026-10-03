package Uma_Abordagem_sobre_Programacao_Java.capituloVI;

import javax.swing.JOptionPane;

public class Cotacao {
    public static void main(String args[]) {
        double cotacao = Double.parseDouble(JOptionPane.showInputDialog("Qual a cotação do dia de hoje?"));

        double conversao = cotacao * 100;

        JOptionPane.showMessageDialog(null, "O valor de $100 está a R$ " + conversao);
    }

}
