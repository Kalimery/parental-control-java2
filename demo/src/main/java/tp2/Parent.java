package tp2;

import java.util.ArrayList;
import java.util.List;

public class Parent {

    private String name;
    private String email;
    private List<Adolescent> adolescents = new ArrayList<>();

    public Parent(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public void addAdolescent(Adolescent t) {
        adolescents.add(t);
    }

    public List<Adolescent> getAdolescents() {
        return adolescents;
    }

    public void displayInfo() {
        System.out.println("Parent: " + name + " | Email: " + email);
        if (adolescents.isEmpty()) {
            System.out.println("  No adolescents linked.");
        } else {
            System.out.println("  Adolescents:");
            for (Adolescent a : adolescents) {
                System.out.println("   - " + a.getName() + " (" + a.getAge() + " years)");
            }
        }
    }

    public void setRestriction(Adolescent a, Restriction r) {
        System.out.println(name + " applied restriction to " + a.getName() + ": " +
                r.getType() + " (" + r.getDuration() + " hours)");
        a.addRestriction(r);
    }

    public void triggerSecurityAlert(Adolescent a, String type) {
        System.out.println("[ALERT] Security risk detected for " + a.getName() +
                " via " + type.toUpperCase());
    }

  
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
