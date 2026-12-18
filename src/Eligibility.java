import javax.swing.*;

public class Eligibility {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Placement Eligibility Checker");
        frame.setSize(400, 300);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("Placement Eligibility Checker");
        title.setBounds(90, 20, 250, 30);
        frame.add(title);

        JLabel cgpaLabel = new JLabel("Student CGPA:");
        cgpaLabel.setBounds(40, 80, 120, 25);
        frame.add(cgpaLabel);

        JTextField cgpaField = new JTextField();
        cgpaField.setBounds(170, 80, 150, 25);
        frame.add(cgpaField);

        JLabel requiredLabel = new JLabel("Required CGPA:");
        requiredLabel.setBounds(40, 120, 120, 25);
        frame.add(requiredLabel);

        JTextField requiredField = new JTextField();
        requiredField.setBounds(170, 120, 150, 25);
        frame.add(requiredField);

        JButton checkButton = new JButton("Check Eligibility");
        checkButton.setBounds(110, 170, 170, 35);
        frame.add(checkButton);

        checkButton.addActionListener(e -> {
            try {
                double studentCGPA =
                        Double.parseDouble(cgpaField.getText());

                double requiredCGPA =
                        Double.parseDouble(requiredField.getText());

                if (studentCGPA < 0 || studentCGPA > 10 ||
                        requiredCGPA < 0 || requiredCGPA > 10) {
                    JOptionPane.showMessageDialog(frame,
                            "CGPA must be between 0 and 10!");
                } else if (studentCGPA >= requiredCGPA) {
                    JOptionPane.showMessageDialog(frame,
                            "Student is Eligible!");
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Student is Not Eligible!");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter valid CGPA numbers!");
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}