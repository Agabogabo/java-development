package Listas.Polimorfismo;

public class SMSNotifier extends BaseNotifier {
    public SMSNotifier() {
        super("SMS");
    }

    @Override
    protected void doSend(String recipient, String message) {
        System.out.println("Sending SMS to" + recipient + ":" + message);
    }
}
