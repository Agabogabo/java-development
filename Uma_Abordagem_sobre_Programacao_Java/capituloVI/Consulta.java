package Uma_Abordagem_sobre_Programacao_Java.capituloVI;

import javax.swing.JOptionPane;

public class Consulta {
    public static void main(String args[]) {
        int loop = 1;
        while (loop == 1) {
            int opcao = Integer.parseInt(JOptionPane.showInputDialog(
                    "\t Consultas Médicas \t \n \n 1 - Inserir novo paciente \n 2 - Inserir novo médico \n 3 - Marcar consulta \n 4 - Desmarcar consulta \n Digite zero para sair"));
            switch (opcao) {
                case 0:
                    JOptionPane.showMessageDialog(null, "Saindo...");
                    loop = 0;
                    break;
                case 1:
                    JOptionPane.showMessageDialog(null, "Inserindo novo paciente...");
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, "Inserindo novo médico...");
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "Marcando consulta...");
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, "Desmarcando consulta...");
                    break;
                default:
                    loop = 1;
                    break;
            }
        }
    }
}
