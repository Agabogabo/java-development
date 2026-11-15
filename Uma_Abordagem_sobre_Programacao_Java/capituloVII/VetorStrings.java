package Uma_Abordagem_sobre_Programacao_Java.capituloVII;

import javax.swing.JOptionPane;

public class VetorStrings {
    public static void main(String args[]) {
        String[] meses = { "Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho", "Julho", "Agosto", "Setembro",
                "Outubro", "Novembro", "Dezembro" };

        for (int i = 0; i < meses.length; i++) {
            JOptionPane.showMessageDialog(null, (i + 1) + "º " + meses[i]);
        }
    }
}