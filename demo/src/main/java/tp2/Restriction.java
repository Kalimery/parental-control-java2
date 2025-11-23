package tp2;

public class Restriction {

    private String type;
    private int duration; 

    public Restriction(String type, int duration) {
        this.type = type;
        this.duration = duration;
    }

    public String getType() {
        return type;
    }

    public int getDuration() {
        return duration;
    }
}