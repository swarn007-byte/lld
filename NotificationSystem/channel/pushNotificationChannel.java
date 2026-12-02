package NotificationSystem.channel;

import NotificationSystem.Notification;

public class PushNotificationChannel implements NotificationChannel {
    @Override
    public void sendNotification(Notification notification) {
        System.out.println("Sending push notification: " + notification.getMessage());
    }
}