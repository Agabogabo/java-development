package Listas.Polimorfismo;

public class Main {
    public static void main(String args[]) {
        NotificationService service = new NotificationService();

        Notifier email = new EmailNotifier();
        Notifier sms = new SMSNotifier();
        Notifier push = new PushNotifier();

        service.register(email);
        service.register(sms);
        service.register(push);

        System.out.println("=== Broadcast ===");
        service.broadcast("alice@example.com", "System maintanence at 22:00");

        System.out.println("\n=== Dynamic Binding direto via array de Notifier ===");
        Notifier[] channels = { new EmailNotifier(), new SMSNotifier(), new PushNotifier() };
        for (Notifier n : channels) {
            n.send("bob@example.com", "Backup finished");
        }

        System.out.println("\n=== Tratamento de Excecao ===");
        try {
            email.send("", "Mensagem que nao sera enviada");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro de validacao capturado: " + e.getMessage());
        }
    }

}
