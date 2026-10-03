package Uma_Abordagem_sobre_Programacao_Java.capituloVI;

import javax.swing.JOptionPane;

public class Endereço {
    public static void main(String args[]) {
        String primeiroNome = JOptionPane.showInputDialog("Digite o seu primeiro nome: ");
        String sobrenome = JOptionPane.showInputDialog("Digite o seu sobrenome: ");
        String logradouro = JOptionPane.showInputDialog("Digite o logradouro(ex: rua, avenida, alameda, etc)");
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite seu número: "));

        JOptionPane.showMessageDialog(null, sobrenome + ", " + primeiroNome + ": " + logradouro + ", " + numero);
    }
}
