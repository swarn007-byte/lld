import java.util.Set;

public class UserPreferences {
    private final String UserId;
    private final Set<ChannelType> preferredChannels;

    public UserPreferences(String userId, Set<ChannelType> preferredChannels) {
        this.UserId = userId;
        this.preferredChannels = preferredChannels;
    }
    public String getUserId() {
        return UserId;
    }
    public Set<ChannelType> getPreferredChannels() {
        return preferredChannels;
    }
}


// as this class has no setters there are only getters , so this is immutable object and thread-safe ;
// only the class that support setters for their object is mutable;