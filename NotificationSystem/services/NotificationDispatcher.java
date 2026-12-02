
import java.util.Set;
public class NotificationDispatcher {
    private final userPreferencesService userPreferencesService;

    public NotificationDispatcher(userPreferencesService userPreferencesService) {
        this.userPreferencesService = userPreferencesService;
    }

    public void dispatchNotification(Notification notification) {
        userPreference preference = userPreferencesService.getPreferences(notification.getUserID());
        // if (preference != null) {
        //     if (preference.getNotificationChannels().contains(notification.getChannel())) {
        //         notificationService.sendNotification(notification);
        //     }
        // }
        //
        Set<ChannelType> channels= preference.getPreferredChannels();

        for (ChannelType channel : channels) {
            if (channel == notification.getChannel()) {
                notificationService.sendNotification(notification);
            }
        }
    }


}
