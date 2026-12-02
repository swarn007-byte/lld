//it stores channel preferences for users

import java.util.HashMap;
import java.util.Map;
import java.util.Set;


import NotificationSystem.enums.ChannelType;
import NotificationSystem.entities.userPreferences;

public class userPreferencesService {
    private final Map<String, userPreferences> preferences = new HashMap<>();


    public void savePreferences(userPreferences preferences) {
        this.preferences.put(preferences.getUserId(), preferences);
    }

    public userPreferences getPreferences(String userId) {
        return this.preferences.get(userId);
    }

    public void deletePreferences(String userId) {
        this.preferences.remove(userId);
    }
}
