package Uma_Abordagem_sobre_Programacao_Java.capituloIII;

public class ExemploMetodos {
    public static void escreverBoasVindas() {
        System.out.println("Olá Pessoal");
        System.out.println("Bem vindos ao curso de Java...");
    }

    public static void listarChamada() {
        System.out.println("Estão presentes os cursistas:");
        System.out.println("João\nMaria\nPedro\nGilberto\nIzaBella");
    }

    public static void main(String[] args) {
        escreverBoasVindas();
        int i = 10;
        listarChamada();
        // Se chegaram mais alunos, serão novamente sudados
        escreverBoasVindas();
        // Um método pode ser chamado quantas vezes forem necessárias
    }
}
