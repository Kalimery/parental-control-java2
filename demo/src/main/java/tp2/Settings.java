package tp2;

public class Settings {

    private boolean nightMode;
    private boolean notificationsEnabled;

    public Settings(boolean nightMode, boolean notificationsEnabled) {
        this.nightMode = nightMode;
        this.notificationsEnabled = notificationsEnabled;
    }

    public void setNightMode(boolean nightMode) {
        this.nightMode = nightMode;
    }

    public void setNotificationsEnabled(boolean notificationsEnabled) {
        this.notificationsEnabled = notificationsEnabled;
    }

    // Method to get settings info for GUI display
    public String getSettingsInfo() {
        return "Settings:\n - Night Mode: " + (nightMode ? "ON" : "OFF") +
               "\n - Notifications: " + (notificationsEnabled ? "ON" : "OFF");
    }

    public boolean isNightMode() {
        return nightMode;
    }

    public boolean isNotificationsEnabled() {
        return notificationsEnabled;
    }
}
