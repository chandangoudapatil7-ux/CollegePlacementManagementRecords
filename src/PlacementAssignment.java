import javax.swing.*;
import java.awt.*;
import java.io.*;

public class PlacementAssignment {

    // Check whether Student USN exists
    public static boolean studentExists(String usn) {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader("students.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);

                if (data.length > 1 &&
                        data[1].trim().equalsIgnoreCase(usn)) {
                    return true;
                }
            }

        } catch (IOException e) {
            return false;
        }

        return false;
    }

    // Check whether Company exists
    public static boolean companyExists(String company) {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader("companies.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);

                if (data.length > 0 &&
                        data[0].trim().equalsIgnoreCase(company)) {
                    return true;
                }
            }

        } catch (IOException e) {
            return false;
        }

        return false;
    }

    // Check whether Student is already placed
    public static boolean placementExists(String usn) {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader("placements.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);

                if (data.length > 0 &&
                        data[0].trim().equalsIgnoreCase(usn)) {
                    return true;
                }
            }

        } catch (FileNotFoundException e) {
            return false;
        } catch (IOException e) {
            return false;
        }

        return false;
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Placement Assignment");
        frame.setSize(450, 350);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("Student Placement Assignment");
        title.setBounds(90, 20, 280, 30);
        frame.add(title);

        JLabel usnLabel = new JLabel("Student USN:");
        usnLabel.setBounds(40, 80, 120, 25);
        frame.add(usnLabel);

        JTextField usnField = new JTextField();
        usnField.setBounds(180, 80, 200, 25);
        frame.add(usnField);

        JLabel companyLabel = new JLabel("Company Name:");
        companyLabel.setBounds(40, 125, 120, 25);
        frame.add(companyLabel);

        JTextField companyField = new JTextField();
        companyField.setBounds(180, 125, 200, 25);
        frame.add(companyField);

        JLabel roleLabel = new JLabel("Job Role:");
        roleLabel.setBounds(40, 170, 120, 25);
        frame.add(roleLabel);

        JTextField roleField = new JTextField();
        roleField.setBounds(180, 170, 200, 25);
        frame.add(roleField);

        JLabel packageLabel = new JLabel("Package (LPA):");
        packageLabel.setBounds(40, 215, 120, 25);
        frame.add(packageLabel);

        JTextField packageField = new JTextField();
        packageField.setBounds(180, 215, 200, 25);
        frame.add(packageField);

        JButton assignButton = new JButton("Assign Placement");
        assignButton.setBounds(130, 270, 180, 35);
        frame.add(assignButton);

        assignButton.addActionListener(e -> {

            String usn = usnField.getText().trim();
            String company = companyField.getText().trim();
            String role = roleField.getText().trim();
            String salary = packageField.getText().trim();

            if (usn.isEmpty() || company.isEmpty() ||
                    role.isEmpty() || salary.isEmpty()) {

                JOptionPane.showMessageDialog(frame,
                        "Please fill all fields!");
                return;
            }

            if (!studentExists(usn)) {
                JOptionPane.showMessageDialog(frame,
                        "Student USN not found!");
                return;
            }

            if (!companyExists(company)) {
                JOptionPane.showMessageDialog(frame,
                        "Company not found!");
                return;
            }

            if (placementExists(usn)) {
                JOptionPane.showMessageDialog(frame,
                        "This student is already placed!");
                return;
            }

            try {
                double packageValue = Double.parseDouble(salary);

                if (!Double.isFinite(packageValue) ||
                        packageValue <= 0) {
                    JOptionPane.showMessageDialog(frame,
                            "Enter a valid package greater than zero!");
                    return;
                }

                try (FileWriter writer =
                             new FileWriter("placements.txt", true)) {

                    writer.write(usn + "," + company + "," +
                            role + "," + salary + "\n");
                }

                JOptionPane.showMessageDialog(frame,
                        "Placement Assigned Successfully!");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Enter a valid package amount!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Error saving placement!");
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}