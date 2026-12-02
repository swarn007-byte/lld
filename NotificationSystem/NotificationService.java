import NotificationSystem.services.NotificationDispatcher;

public class NotificationService {
    private NotificationDispatcher notificationDispatcher;

    public NotificationService(NotificationDispatcher notificationDispatcher) {
        this.notificationDispatcher = notificationDispatcher;
    }

    public void sendNotification(String message) {
        notificationDispatcher.dispatch(message);
    }
}
