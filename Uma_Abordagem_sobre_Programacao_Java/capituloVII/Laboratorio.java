package Uma_Abordagem_sobre_Programacao_Java.capituloVII;

import javax.swing.JOptionPane;

public class Laboratorio {
    public static void main(String args[]) {
        String[] responsavel = new String[12];

        for (int i = 0; i < responsavel.length; i++) {
            responsavel[i] = JOptionPane.showInputDialog("Digitar nome do Responsavel pelo Mês " + (i + 1));
        }
        JOptionPane.showMessageDialog(null,
                "Relatório do Laboratório: \n" + "Mês 1: --> " + responsavel[0] + "\n" + "Mês 2: -->" + responsavel[1]
                        + "\n" + "Mês 3: --> " + responsavel[2] + "\n" + "Mês 4: --> " + responsavel[3] + "\n"
                        + "Mês 5: --> " + responsavel[4] + "\n" + "Mês 6: --> " + responsavel[5] + "\n" + "Mês 7: --> "
                        + responsavel[6] + "\n" + "Mês 8: --> " + responsavel[7] + "\n" + "Mês 9: --> " + responsavel[8]
                        + "\n" + "Mês 10: --> " + responsavel[9] + "\n" + "Mês 11: --> " + responsavel[10] + "\n"
                        + "Mês 12: --> " + responsavel[11] + "\n");
    }
}
