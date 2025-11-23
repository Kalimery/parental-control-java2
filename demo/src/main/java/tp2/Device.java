package tp2;

public class Device implements Controllable {

    private String name;
    private String os;
    private boolean restricted;

    public Device(String name, String os) {
        this.name = name;
        this.os = os;
        this.restricted = false;
    }

    @Override
    public void applyRestriction() {
        this.restricted = true;
        System.out.println("Restriction activated on device: " + name);
    }

    @Override
    public void removeRestriction() {
        this.restricted = false;
        System.out.println("Restrictions removed from device: " + name);
    }

    // Method to get device info for GUI display
    public String getDeviceInfo() {
        return "Device: " + name + " | OS: " + os + " | Restricted: " + (restricted ? "YES" : "NO");
    }

    public String getName() {
        return name;
    }

    public String getOs() {
        return os;
    }
}
