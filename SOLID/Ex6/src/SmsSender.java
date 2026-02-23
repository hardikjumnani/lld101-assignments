import java.util.Objects;

public class SmsSender extends NotificationSender {
    public SmsSender(AuditLog audit) {
        super(audit);
    }

    @Override
    public void send(Notification n) {
        Objects.requireNonNull(n);
        // Explicitly ignores subject (permitted by contract as it doesn't corrupt body)
        System.out.println("SMS -> to=" + n.phone + " body=" + n.body);
        audit.add("sms sent");
    }
}
