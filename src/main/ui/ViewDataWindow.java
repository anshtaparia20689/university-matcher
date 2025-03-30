package ui;

import model.*;

import javax.swing.*;
import java.awt.*;

// Represents the window that allows viewing all students and selecting a specific student to view details
public class ViewDataWindow extends JDialog {

    private JComboBox<String> studentSelector; // dropdown to select a student
    private JTextArea displayArea;             // text area to show selected student's details

    // EFFECTS: constructs the View Data popup dialog and displays it
    public ViewDataWindow() {
        setTitle("View Students & Universities");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setModal(true);

        setupUI();
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: sets up dropdown, display area, and buttons for selection and closing
    private void setupUI() {
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout());
        topPanel.add(new JLabel("Select Student:"));

        studentSelector = new JComboBox<>();
        for (Student s : CollegeStudentAppUI.getStudentList().getStudentList()) {
            studentSelector.addItem(s.getName());
        }
        topPanel.add(studentSelector);

        JButton viewButton = new JButton("View");
        viewButton.addActionListener(e -> {
            String selectedStudent = (String) studentSelector.getSelectedItem();
            if (selectedStudent != null) {
                displayStudentInfo(selectedStudent);
            }
        });
        topPanel.add(viewButton);

        getScrollPane(topPanel);
    }

    // EFFECTS: Adds a scrollable text area and a close button to the window layout.
    private void getScrollPane(JPanel topPanel) {
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        topPanel.add(closeButton);

        add(topPanel, BorderLayout.NORTH);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        add(scrollPane, BorderLayout.CENTER);
    }

    // EFFECTS: displays the selected student's information in the text area
    private void displayStudentInfo(String studentName) {
        Student student = CollegeStudentAppUI.getStudentList().findStudentByName(studentName);
        if (student == null) {
            displayArea.setText("Student not found.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Name: ").append(student.getName()).append("\n\n");
        sb.append("Courses:\n");
        for (Course c : student.getCourses()) {
            sb.append(" - ").append(c.getSubject()).append(": ").append(c.getGrade()).append("\n");
        }

        sb.append("\nExtracurriculars:\n");
        for (Extracurricular e : student.getExtraCurricular()) {
            sb.append(" - ").append(e.getName()).append(" (Type: ").append(e.getType()).append(")\n");
        }

        sb.append("\nInterested Universities:\n");
        for (University u : student.getUniversities()) {
            sb.append(" - ").append(u.getName()).append(" (Location: ").append(u.getLocation()).append(")\n");
        }

        displayArea.setText(sb.toString());
    }
}
