import javax.swing.*;
import java.io.*;

public class Company {

    public static boolean companyExists(String id) {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader("companies.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);

                if (data.length > 1 &&
                        data[1].trim().equalsIgnoreCase(id)) {
                    return true;
                }
            }

        } catch (IOException ex) {
            // File may not exist yet
        }

        return false;
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Company Management");
        frame.setSize(450, 450);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("Company Registration");
        title.setBounds(130, 20, 200, 30);
        frame.add(title);

        JLabel nameLabel = new JLabel("Company Name:");
        nameLabel.setBounds(40, 80, 120, 25);
        frame.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(180, 80, 200, 25);
        frame.add(nameField);

        JLabel idLabel = new JLabel("Company ID:");
        idLabel.setBounds(40, 130, 120, 25);
        frame.add(idLabel);

        JTextField idField = new JTextField();
        idField.setBounds(180, 130, 200, 25);
        frame.add(idField);

        JLabel roleLabel = new JLabel("Job Role:");
        roleLabel.setBounds(40, 180, 120, 25);
        frame.add(roleLabel);

        JTextField roleField = new JTextField();
        roleField.setBounds(180, 180, 200, 25);
        frame.add(roleField);

        JLabel cgpaLabel = new JLabel("Required CGPA:");
        cgpaLabel.setBounds(40, 230, 120, 25);
        frame.add(cgpaLabel);

        JTextField cgpaField = new JTextField();
        cgpaField.setBounds(180, 230, 200, 25);
        frame.add(cgpaField);

        JLabel packageLabel = new JLabel("Package (LPA):");
        packageLabel.setBounds(40, 280, 120, 25);
        frame.add(packageLabel);

        JTextField packageField = new JTextField();
        packageField.setBounds(180, 280, 200, 25);
        frame.add(packageField);

        JButton register = new JButton("Register Company");
        register.setBounds(130, 340, 180, 35);
        frame.add(register);

        register.addActionListener(e -> {

            String companyName = nameField.getText().trim();
            String companyId = idField.getText().trim();
            String jobRole = roleField.getText().trim();
            String cgpaText = cgpaField.getText().trim();
            String packageText = packageField.getText().trim();

            if (companyName.isEmpty() || companyId.isEmpty() ||
                    jobRole.isEmpty() || cgpaText.isEmpty() ||
                    packageText.isEmpty()) {

                JOptionPane.showMessageDialog(frame,
                        "Please fill all fields!");
                return;
            }

            double requiredCgpa;
            double salaryPackage;

            try {
                requiredCgpa = Double.parseDouble(cgpaText);
                salaryPackage = Double.parseDouble(packageText);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "CGPA and Package must be numeric!");
                return;
            }

            if (!Double.isFinite(requiredCgpa) ||
                    requiredCgpa < 0 || requiredCgpa > 10) {

                JOptionPane.showMessageDialog(frame,
                        "Required CGPA must be between 0 and 10!");
                return;
            }

            if (!Double.isFinite(salaryPackage) ||
                    salaryPackage <= 0) {

                JOptionPane.showMessageDialog(frame,
                        "Package must be a positive number!");
                return;
            }

            if (companyExists(companyId)) {
                JOptionPane.showMessageDialog(frame,
                        "This Company ID is already registered!");
                return;
            }

            try (FileWriter writer =
                         new FileWriter("companies.txt", true)) {

                writer.write(
                        companyName + "," +
                                companyId + "," +
                                jobRole + "," +
                                cgpaText + "," +
                                packageText + "\n"
                );

                JOptionPane.showMessageDialog(frame,
                        "Company Registered Successfully!\nData Saved!");

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Error saving company details!");
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}