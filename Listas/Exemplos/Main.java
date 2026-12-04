package Listas.Exemplos;

public class Main {
    public static void main(String[] args) {
        try {
            Ticket t1 = new SupportTicket("Login");
            Ticket t2 = new BugTicket("Erro ao salvar", 3);
            TicketProcessor.process(t1);
            TicketProcessor.process(t2);
            System.out.println(t1.summary());
            System.out.println(t2.summary());
            if (t2 instanceof Prioritizable) {
                Prioritizable p = (Prioritizable) t2;
                System.out.println("prioridade=" + p.priority());
            }
        } catch (InvalidTicketException e) {
            System.out.println(e.getMessage());
        }
    }
}
