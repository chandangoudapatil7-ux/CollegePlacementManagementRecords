import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PlacementRecords {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Placement Records");
        frame.setSize(950, 450);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTabbedPane tabs = new JTabbedPane();

        // Student Records
        String[] studentColumns = {
                "Name", "USN", "Branch", "Semester",
                "CGPA", "Email", "Phone"
        };

        DefaultTableModel studentModel =
                new DefaultTableModel(studentColumns, 0);

        JTable studentTable = new JTable(studentModel);

        try (BufferedReader reader =
                     new BufferedReader(new FileReader("students.txt"))) {

            String line;
            while ((line = reader.readLine()) != null) {
                studentModel.addRow(line.split(",", -1));
            }

        } catch (IOException e) {
            System.out.println("Student records file not found!");
        }

        // Company Records
        String[] companyColumns = {
                "Company Name", "Company ID", "Job Role",
                "Required CGPA", "Package (LPA)"
        };

        DefaultTableModel companyModel =
                new DefaultTableModel(companyColumns, 0);

        JTable companyTable = new JTable(companyModel);

        try (BufferedReader reader =
                     new BufferedReader(new FileReader("companies.txt"))) {

            String line;
            while ((line = reader.readLine()) != null) {
                companyModel.addRow(line.split(",", -1));
            }

        } catch (IOException e) {
            System.out.println("Company records file not found!");
        }

        // Placement Assignment Records
        String[] placementColumns = {
                "Student USN", "Company Name",
                "Job Role", "Package (LPA)"
        };

        DefaultTableModel placementModel =
                new DefaultTableModel(placementColumns, 0);

        JTable placementTable = new JTable(placementModel);

        try (BufferedReader reader =
                     new BufferedReader(new FileReader("placements.txt"))) {

            String line;
            while ((line = reader.readLine()) != null) {
                placementModel.addRow(line.split(",", -1));
            }

        } catch (IOException e) {
            System.out.println("Placement records file not found!");
        }

        // Add Tabs
        tabs.addTab("Student Records",
                new JScrollPane(studentTable));

        tabs.addTab("Company Records",
                new JScrollPane(companyTable));

        tabs.addTab("Placement Assignment Records",
                new JScrollPane(placementTable));

        frame.add(tabs, BorderLayout.CENTER);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}