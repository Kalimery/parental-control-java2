package tp2;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            Parent parent = null;
            Device device = null;
            Settings settings = null;

            while (true) {
                System.out.println("\n=== PARENTAL CONTROL MENU ===");
                System.out.println("1. Create Parent & Adolescent");
                System.out.println("2. Create Device & Settings");
                System.out.println("3. Add Restriction");
                System.out.println("4. Show Info");
                System.out.println("5. Apply Device Restriction");
                System.out.println("6. Toggle Settings");
                System.out.println("7. Set & Check Quiet Hours");
                System.out.println("8. Send Security Alert");
                System.out.println("9. Exit");
                System.out.print("Choose: ");

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Parent name: ");
                        String pname = scanner.nextLine();
                        System.out.print("Parent email: ");
                        String pemail = scanner.nextLine();
                        parent = new Parent(pname, pemail);

                        System.out.print("Adolescent name: ");
                        String tname = scanner.nextLine();
                        System.out.print("Adolescent age: ");
                        int age = Integer.parseInt(scanner.nextLine());

                        parent.addAdolescent(new Adolescent(tname, age));
                        System.out.println("Parent + adolescent created.");
                        break;

                    case 2:
                        System.out.print("Device name: ");
                        String d = scanner.nextLine();
                        System.out.print("OS: ");
                        String os = scanner.nextLine();
                        device = new Device(d, os);

                        System.out.print("Night mode (true/false): ");
                        boolean nm = Boolean.parseBoolean(scanner.nextLine());
                        System.out.print("Notifications ON (true/false): ");
                        boolean notif = Boolean.parseBoolean(scanner.nextLine());
                        settings = new Settings(nm, notif);

                        System.out.println("Device + settings created.");
                        break;

                    case 3:
                        if (parent == null) { System.out.println("Parent not created."); break; }
                        List<Adolescent> teens = parent.getAdolescents();
                        if (teens.isEmpty()) { System.out.println("No adolescents available."); break; }

                        for (int i = 0; i < teens.size(); i++)
                            System.out.println((i + 1) + ". " + teens.get(i).getName());

                        System.out.print("Choose adolescent: ");
                        Adolescent selected = teens.get(Integer.parseInt(scanner.nextLine()) - 1);

                        System.out.print("Restriction type: ");
                        String rtype = scanner.nextLine();
                        System.out.print("Duration (hours): ");
                        int rdur = Integer.parseInt(scanner.nextLine());

                        parent.setRestriction(selected, new Restriction(rtype, rdur));
                        break;

                    case 4:
                        if (parent != null) parent.displayInfo();
                        if (device != null) device.showDeviceInfo();
                        if (settings != null) settings.displaySettings();
                        break;

                    case 5:
                        if (device != null) device.applyRestriction();
                        break;

                    case 6:
                        if (settings != null) {
                            System.out.print("Night mode (true/false): ");
                            settings.setNightMode(Boolean.parseBoolean(scanner.nextLine()));
                            System.out.print("Notifications (true/false): ");
                            settings.setNotificationsEnabled(Boolean.parseBoolean(scanner.nextLine()));
                            System.out.println("Settings updated.");
                        }
                        break;

                    case 7:
                        if (parent != null) {
                            teens = parent.getAdolescents();
                            for (int i = 0; i < teens.size(); i++)
                                System.out.println((i + 1) + ". " + teens.get(i).getName());

                            System.out.print("Choose adolescent: ");
                            selected = teens.get(Integer.parseInt(scanner.nextLine()) - 1);

                            System.out.print("Quiet start: ");
                            int qs = Integer.parseInt(scanner.nextLine());
                            System.out.print("Quiet end: ");
                            int qe = Integer.parseInt(scanner.nextLine());

                            selected.setQuietHours(qs, qe);

                            System.out.print("Check hour: ");
                            int h = Integer.parseInt(scanner.nextLine());
                            System.out.println(selected.isAccessAllowed(h) ? "Access allowed." : "Access blocked.");
                        }
                        break;

                    case 8:
                        if (parent != null) {
                            teens = parent.getAdolescents();
                            for (int i = 0; i < teens.size(); i++)
                                System.out.println((i + 1) + ". " + teens.get(i).getName());

                            System.out.print("Choose adolescent: ");
                            selected = teens.get(Integer.parseInt(scanner.nextLine()) - 1);

                            System.out.print("Alert type (sms/email/push): ");
                            String alert = scanner.nextLine();
                            parent.triggerSecurityAlert(selected, alert);
                        }
                        break;

                    case 9:
                        System.out.println("Goodbye.");
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }
            }
        }
    }
}
