public abstract class NotificationSender {
    protected final AuditLog audit;

    protected NotificationSender(AuditLog audit) {
        this.audit = audit;
    }

    /**
     * Sends a notification.
     * 
     * @param n The notification to send. Must not be null.
     * @throws IllegalArgumentException if the notification contains values
     *                                  incompatible with the channel (e.g. invalid
     *                                  phone).
     * @throws NullPointerException     if n is null.
     */
    public abstract void send(Notification n);
}
