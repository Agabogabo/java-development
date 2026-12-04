package Listas.Polimorfismo;

public abstract class BaseNotifier implements Notifier {
    protected final String channelName;

    public BaseNotifier(String channelName) {
        if (channelName == null || channelName.isBlank()) {
            throw new IllegalArgumentException("Channel name cannot be null or empty.");
        }
        this.channelName = channelName;
    }

    @Override
    public final void send(String recipient, String message) {
        if (recipient == null || recipient.isBlank() || message == null || message.isBlank()) {
            throw new IllegalArgumentException("Recipient and message cannot be null or empty.");
        }
        doSend(recipient, message);
        System.out.println("[" + channelName + "] Message sent to " + recipient + ".");
    }

    protected abstract void doSend(String recipient, String message);

    public String getChannelName() {
        return channelName;
    }
}
