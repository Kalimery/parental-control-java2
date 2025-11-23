package tp2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class MainGUI extends JFrame {

    private Parent parent;
    private Device device;
    private Settings settings;

    public MainGUI() {
        setTitle("Parental Control");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel for buttons
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(9, 1, 5, 5));

        JButton btnCreateParent = new JButton("1. Create Parent & Adolescent");
        JButton btnCreateDevice = new JButton("2. Create Device & Settings");
        JButton btnAddRestriction = new JButton("3. Add Restriction");
        JButton btnShowInfo = new JButton("4. Show Info");
        JButton btnApplyDevice = new JButton("5. Apply Device Restriction");
        JButton btnToggleSettings = new JButton("6. Toggle Settings");
        JButton btnQuietHours = new JButton("7. Set & Check Quiet Hours");
        JButton btnSecurityAlert = new JButton("8. Send Security Alert");
        JButton btnExit = new JButton("9. Exit");

        panel.add(btnCreateParent);
        panel.add(btnCreateDevice);
        panel.add(btnAddRestriction);
        panel.add(btnShowInfo);
        panel.add(btnApplyDevice);
        panel.add(btnToggleSettings);
        panel.add(btnQuietHours);
        panel.add(btnSecurityAlert);
        panel.add(btnExit);

        add(panel);

        // Button actions
        btnCreateParent.addActionListener(e -> createParent());
        btnCreateDevice.addActionListener(e -> createDevice());
        btnAddRestriction.addActionListener(e -> addRestriction());
        btnShowInfo.addActionListener(e -> showInfo());
        btnApplyDevice.addActionListener(e -> applyDeviceRestriction());
        btnToggleSettings.addActionListener(e -> toggleSettings());
        btnQuietHours.addActionListener(e -> setQuietHours());
        btnSecurityAlert.addActionListener(e -> sendSecurityAlert());
        btnExit.addActionListener(e -> System.exit(0));
    }

    private void createParent() {
        String pname = JOptionPane.showInputDialog(this, "Parent name:");
        String pemail = JOptionPane.showInputDialog(this, "Parent email:");
        parent = new Parent(pname, pemail);

        String tname = JOptionPane.showInputDialog(this, "Adolescent name:");
        int age = Integer.parseInt(JOptionPane.showInputDialog(this, "Adolescent age:"));
        parent.addAdolescent(new Adolescent(tname, age));

        JOptionPane.showMessageDialog(this, "Parent + Adolescent created!");
    }

    private void createDevice() {
        String d = JOptionPane.showInputDialog(this, "Device name:");
        String os = JOptionPane.showInputDialog(this, "OS:");
        device = new Device(d, os);

        boolean nm = Boolean.parseBoolean(JOptionPane.showInputDialog(this, "Night mode (true/false):"));
        boolean notif = Boolean.parseBoolean(JOptionPane.showInputDialog(this, "Notifications (true/false):"));
        settings = new Settings(nm, notif);

        JOptionPane.showMessageDialog(this, "Device + Settings created!");
    }

    private void addRestriction() {
        if (parent == null) {
            JOptionPane.showMessageDialog(this, "Parent not created.");
            return;
        }
        List<Adolescent> teens = parent.getAdolescents();
        if (teens.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No adolescents available.");
            return;
        }

        String[] names = teens.stream().map(Adolescent::getName).toArray(String[]::new);
        String selectedName = (String) JOptionPane.showInputDialog(this,
                "Choose adolescent:", "Select",
                JOptionPane.QUESTION_MESSAGE, null, names, names[0]);
        Adolescent selected = teens.stream().filter(t -> t.getName().equals(selectedName)).findFirst().get();

        String rtype = JOptionPane.showInputDialog(this, "Restriction type:");
        int rdur = Integer.parseInt(JOptionPane.showInputDialog(this, "Duration (hours):"));
        parent.setRestriction(selected, new Restriction(rtype, rdur));
    }

    private void showInfo() {
        StringBuilder info = new StringBuilder();
        if (parent != null) {
            info.append("Parent: ").append(parent.getName()).append(" | Email: ").append(parent.getEmail()).append("\n");
            for (Adolescent a : parent.getAdolescents()) {
                info.append(" - ").append(a.getName()).append(" (").append(a.getAge()).append(" years)\n");
            }
        }
        if (device != null) info.append(device.getDeviceInfo()).append("\n");
        if (settings != null) info.append(settings.getSettingsInfo()).append("\n");

        JOptionPane.showMessageDialog(this, info.toString(), "Info", JOptionPane.INFORMATION_MESSAGE);
    }

    private void applyDeviceRestriction() {
        if (device != null) device.applyRestriction();
        else JOptionPane.showMessageDialog(this, "Device not created.");
    }

    private void toggleSettings() {
        if (settings == null) {
            JOptionPane.showMessageDialog(this, "Settings not created.");
            return;
        }
        boolean nm = Boolean.parseBoolean(JOptionPane.showInputDialog(this, "Night mode (true/false):"));
        boolean notif = Boolean.parseBoolean(JOptionPane.showInputDialog(this, "Notifications (true/false):"));
        settings.setNightMode(nm);
        settings.setNotificationsEnabled(notif);
        JOptionPane.showMessageDialog(this, "Settings updated.");
    }

    private void setQuietHours() {
        if (parent == null) return;
        List<Adolescent> teens = parent.getAdolescents();
        String[] names = teens.stream().map(Adolescent::getName).toArray(String[]::new);
        String selectedName = (String) JOptionPane.showInputDialog(this, "Choose adolescent:", "Select",
                JOptionPane.QUESTION_MESSAGE, null, names, names[0]);
        Adolescent selected = teens.stream().filter(t -> t.getName().equals(selectedName)).findFirst().get();

        int qs = Integer.parseInt(JOptionPane.showInputDialog(this, "Quiet start:"));
        int qe = Integer.parseInt(JOptionPane.showInputDialog(this, "Quiet end:"));
        selected.setQuietHours(qs, qe);

        int h = Integer.parseInt(JOptionPane.showInputDialog(this, "Check hour:"));
        String result = selected.isAccessAllowed(h) ? "Access allowed." : "Access blocked.";
        JOptionPane.showMessageDialog(this, result);
    }

    private void sendSecurityAlert() {
        if (parent == null) return;
        List<Adolescent> teens = parent.getAdolescents();
        String[] names = teens.stream().map(Adolescent::getName).toArray(String[]::new);
        String selectedName = (String) JOptionPane.showInputDialog(this, "Choose adolescent:", "Select",
                JOptionPane.QUESTION_MESSAGE, null, names, names[0]);
        Adolescent selected = teens.stream().filter(t -> t.getName().equals(selectedName)).findFirst().get();

        String alert = JOptionPane.showInputDialog(this, "Alert type (sms/email/push):");
        parent.triggerSecurityAlert(selected, alert);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainGUI().setVisible(true);
        });
    }
}