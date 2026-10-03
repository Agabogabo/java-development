package Uma_Abordagem_sobre_Programacao_Java.capituloVI;

import javax.swing.JOptionPane;

/*Crie uma classe que recebe o nome de usuario e senha para permitir a troca de senhas. A nova 
senha tem de ser confirmada, ou seja, digitada duas vezes. Se essa nova senha coincidir em ambas
as vezes, então exibir a mensagem "Senha alterada com sucesso!", senão exibir: "Nova senha não confirmada.". */

public class Usuario {
    public static void main(String args[]) {
        JOptionPane.showMessageDialog(null, "Para alterar sua senha, confirme os seus dados.");
        String name = JOptionPane.showInputDialog("Digite o seu nome de Usuario: ");
        String password = JOptionPane.showInputDialog("Digite sua senha: ");
        String newPassword = JOptionPane.showInputDialog("Digite sua nova senha: ");
        String newPasswordCheck = JOptionPane.showInputDialog("Confirme sua nova senha: ");
        if (newPassword.equals(newPasswordCheck)) {
            JOptionPane.showMessageDialog(null, "Senha alterada com sucesso!");
        } else {
            JOptionPane.showMessageDialog(null, "Nova senha não confirmada.");
        }
    }
}