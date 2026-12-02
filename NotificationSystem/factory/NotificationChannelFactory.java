import 

public class NotificationChannelFactory {
    public static NotificationChannel createChannel(ChannelType channelType) {
        switch (channelType) {
            case SMS:
                return new SmsChannel();
            case EMAIL:
                return new EmailChannel();
            case PUSH:
                return new PushChannel();
            default:
                throw new IllegalArgumentException("Unknown channel type: " + channelType);
        }
    }
}