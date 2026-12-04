package Listas.Polimorfismo;

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<Notifier> notifiers = new ArrayList<>();

    public void register(Notifier n) {
        if (n == null) {
            throw new IllegalArgumentException("Notifier cannot be null");
        }
        notifiers.add(n);
    }

    public void broadcast(String recipient, String message) {
        for (Notifier notifier : notifiers) {
            notifier.send(recipient, message);
        }
    }
}
