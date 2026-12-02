import NotificationSystem.Notification;

public interface NotificationChannel {
    void sendNotification(Notification notification);
}

// it helps us follow strategy design pattern . ie. same implementations but different business logic.