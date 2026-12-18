import javax.swing.*;
import java.awt.*;
import java.io.*;

public class Student {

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

        } catch (IOException ex) {
            // File may not exist yet
        }

        return false;
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Registration");

        JLabel title = new JLabel("STUDENT REGISTRATION");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setHorizontalAlignment(JLabel.CENTER);

        JTextField name = new JTextField();
        JTextField usn = new JTextField();
        JTextField branch = new JTextField();
        JTextField semester = new JTextField();
        JTextField cgpa = new JTextField();
        JTextField email = new JTextField();
        JTextField phone = new JTextField();

        JButton submit = new JButton("Register");
        JButton clear = new JButton("Clear");

        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));

        panel.add(new JLabel("Student Name:"));
        panel.add(name);

        panel.add(new JLabel("USN:"));
        panel.add(usn);

        panel.add(new JLabel("Branch:"));
        panel.add(branch);

        panel.add(new JLabel("Semester:"));
        panel.add(semester);

        panel.add(new JLabel("CGPA:"));
        panel.add(cgpa);

        panel.add(new JLabel("Email:"));
        panel.add(email);

        panel.add(new JLabel("Phone Number:"));
        panel.add(phone);

        panel.add(submit);
        panel.add(clear);

        submit.addActionListener(e -> {

            String studentName = name.getText().trim();
            String studentUsn = usn.getText().trim();
            String studentBranch = branch.getText().trim();
            String studentSemester = semester.getText().trim();
            String studentCgpa = cgpa.getText().trim();
            String studentEmail = email.getText().trim();
            String studentPhone = phone.getText().trim();

            if (studentName.isEmpty() || studentUsn.isEmpty() ||
                    studentBranch.isEmpty() || studentSemester.isEmpty() ||
                    studentCgpa.isEmpty() || studentEmail.isEmpty() ||
                    studentPhone.isEmpty()) {

                JOptionPane.showMessageDialog(frame,
                        "Please fill all the fields!");
                return;
            }

            int sem;
            double marks;

            try {
                sem = Integer.parseInt(studentSemester);
                marks = Double.parseDouble(studentCgpa);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Semester must be a whole number and CGPA must be numeric!");
                return;
            }

            if (sem < 1 || sem > 8) {
                JOptionPane.showMessageDialog(frame,
                        "Semester must be between 1 and 8!");
                return;
            }

            if (!Double.isFinite(marks) || marks < 0 || marks > 10) {
                JOptionPane.showMessageDialog(frame,
                        "CGPA must be between 0 and 10!");
                return;
            }

            if (!studentEmail.matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter a valid email address!");
                return;
            }

            if (!studentPhone.matches("[0-9]{10}")) {
                JOptionPane.showMessageDialog(frame,
                        "Phone number must contain exactly 10 digits!");
                return;
            }

            if (studentExists(studentUsn)) {
                JOptionPane.showMessageDialog(frame,
                        "This USN is already registered!");
                return;
            }

            try (FileWriter writer =
                         new FileWriter("students.txt", true)) {

                writer.write(
                        studentName + "," +
                                studentUsn + "," +
                                studentBranch + "," +
                                studentSemester + "," +
                                studentCgpa + "," +
                                studentEmail + "," +
                                studentPhone + "\n"
                );

                JOptionPane.showMessageDialog(frame,
                        "Student Registered Successfully!\nData Saved!");

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Error saving student details!");
            }
        });

        clear.addActionListener(e -> {
            name.setText("");
            usn.setText("");
            branch.setText("");
            semester.setText("");
            cgpa.setText("");
            email.setText("");
            phone.setText("");
        });

        frame.setLayout(new BorderLayout(10, 10));
        frame.add(title, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);

        frame.setSize(500, 450);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}