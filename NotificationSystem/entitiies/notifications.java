public class Notification {
    private ChannelType type;
    private final String userID;
    private final String message;

    public Notification(ChannelType type, String userID, String message) {
        this.type = type;
        this.userID = userID;
        this.message = message;
    }
    public String getUserID(){
        return userID;
    }
    public String getMessage(){
        return message;
    }
    public ChannelType getType(){
        return type;
    }

    public void setType(ChannelType type){
        this.type = type;
    }
}
