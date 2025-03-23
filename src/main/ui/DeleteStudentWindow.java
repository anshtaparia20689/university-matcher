package ui;

import javax.swing.*;
import java.awt.*;

// Represents the window that allows deleting a student from the student list
public class DeleteStudentWindow extends JDialog {

    private JTextField studentNameField; // field for entering the name of the student to delete

    // EFFECTS: constructs the Delete Student popup dialog and displays it
    public DeleteStudentWindow() {
        setTitle("Delete Student");
        setSize(350, 150);
        setLayout(new GridLayout(2, 2));
        setModal(true);
        setLocationRelativeTo(null);

        setupUI();
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: sets up input field and buttons in the dialog
    private void setupUI() {
        add(new JLabel("Student Name:"));
        studentNameField = new JTextField();
        add(studentNameField);

        JButton deleteButton = new JButton("Delete");
        deleteButton.addActionListener(e -> handleDeleteStudent());
        add(deleteButton);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        add(closeButton);
    }

    // MODIFIES: studentList
    // EFFECTS: deletes the student with the given name if they exist
    private void handleDeleteStudent() {
        String name = studentNameField.getText();
        if (new CollegeStudentAppUI(false).getStudentList().removeStudent(name)) {
            JOptionPane.showMessageDialog(this, "Student '" + name + "' removed successfully.");
        } else {
            JOptionPane.showMessageDialog(this, "Student not found.");
        }
    }
}
