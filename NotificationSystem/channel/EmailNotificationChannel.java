

import NotificationSystem.Notification;


public class EmailNotificationChannel implements NotificationChannel {
    @Override
    public void sendNotification(Notification notification) {
        System.out.println("Sending email notification: " + notification.getMessage());
    }
}