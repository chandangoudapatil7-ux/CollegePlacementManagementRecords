import javax.swing.*;
import java.awt.*;

public class Dashboard {

    public static void main(String[] args) {

        JFrame frame = new JFrame("College Placement Management System");
        frame.setSize(650, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(25, 55, 95));
        header.setPreferredSize(new Dimension(650, 100));
        header.setLayout(new GridLayout(2, 1));

        JLabel title = new JLabel(
                "COLLEGE PLACEMENT MANAGEMENT SYSTEM",
                SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel welcome = new JLabel(
                "Welcome, Admin!",
                SwingConstants.CENTER);
        welcome.setForeground(Color.WHITE);
        welcome.setFont(new Font("Arial", Font.PLAIN, 15));

        header.add(title);
        header.add(welcome);

        // Main Panel
        JPanel panel = new JPanel();
        panel.setBackground(new Color(235, 242, 250));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        panel.setLayout(new GridLayout(3, 2, 20, 20));

        // Buttons
        JButton student = new JButton("Student Management");
        JButton company = new JButton("Company Management");
        JButton eligibility = new JButton("Placement Eligibility");
        JButton records = new JButton("Placement Records");
        JButton placement = new JButton("Placement Assignment");
        JButton logout = new JButton("Logout");

        JButton[] buttons = {
                student, company, eligibility,
                records, placement, logout
        };

        for (JButton button : buttons) {
            button.setFont(new Font("Arial", Font.BOLD, 15));
            button.setBackground(new Color(35, 90, 150));
            button.setForeground(Color.WHITE);
            button.setFocusPainted(false);
        }

        logout.setBackground(new Color(180, 55, 55));

        // Button Actions
        student.addActionListener(e -> Student.main(args));
        company.addActionListener(e -> Company.main(args));
        eligibility.addActionListener(e -> Eligibility.main(args));
        records.addActionListener(e -> PlacementRecords.main(args));
        placement.addActionListener(e -> PlacementAssignment.main(args));

        logout.addActionListener(e -> {
            frame.dispose();
            Login.main(args);
        });

        // Add Buttons
        for (JButton button : buttons) {
            panel.add(button);
        }

        frame.add(header, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);

        frame.setVisible(true);
    }
}