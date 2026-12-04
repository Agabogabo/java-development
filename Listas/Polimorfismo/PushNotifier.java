package Listas.Polimorfismo;

public class PushNotifier extends BaseNotifier {
    public PushNotifier() {
        super("PUSH");
    }

    protected void doSend(String recipient, String message) {
        System.out.println("Sending PUSH to" + recipient + ":" + message);
    }
}
