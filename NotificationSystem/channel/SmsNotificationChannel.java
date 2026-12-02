import NotificationSystem.Notification;

public class SmsNotificationChannel implements NotificationChannel {
    @Override
    public void sendNotification(Notification notification) {
        System.out.println("Sending SMS notification: " + notification.getMessage());
    }
}
