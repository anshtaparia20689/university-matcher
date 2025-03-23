package ui;

import model.*;

import javax.swing.*;
import java.awt.*;

// Represents the window that allows adding a new student and associating them with a university
public class AddStudentWindow extends JDialog {

    private JTextField studentNameField;      // field for entering student name
    private JComboBox<String> universitySelector; // dropdown for selecting a university

    // EFFECTS: constructs the Add Student popup dialog and displays it
    public AddStudentWindow() {
        setTitle("Add Student");
        setSize(400, 200);
        setLayout(new GridLayout(3, 2));
        setLocationRelativeTo(null);
        setModal(true);

        setupInputFields();
        setupButtons();

        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: sets up the UI components for student input and university selection
    private void setupInputFields() {
        add(new JLabel("Student Name:"));
        studentNameField = new JTextField();
        add(studentNameField);

        add(new JLabel("Select University to Associate:"));
        universitySelector = new JComboBox<>();
        for (University uni : new CollegeStudentAppUI(false).getuniversityList()) {
            universitySelector.addItem(uni.getName());
        }
        add(universitySelector);
    }

    // MODIFIES: this
    // EFFECTS: sets up buttons to add the student or close the dialog
    private void setupButtons() {
        JButton addButton = new JButton("Add");
        addButton.addActionListener(e -> handleAddStudent());
        add(addButton);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        add(closeButton);
    }

    // MODIFIES: studentList
    // EFFECTS: adds a new student and associates them with a university if selected
    private void handleAddStudent() {
        String studentName = studentNameField.getText();
        String selectedUniName = (String) universitySelector.getSelectedItem();

        if (!studentName.isEmpty()) {
            if (new CollegeStudentAppUI(false).getStudentList().addStudent(studentName)) {
                Student student = new CollegeStudentAppUI(false).getStudentList().findStudentByName(studentName);
                if (student != null && selectedUniName != null) {
                    for (University uni : new CollegeStudentAppUI(false).getuniversityList()) {
                        if (uni.getName().equalsIgnoreCase(selectedUniName)) {
                            student.addUniversity(uni);
                            break;
                        }
                    }
                }
                JOptionPane.showMessageDialog(this, "Student added: " + studentName);
            } else {
                JOptionPane.showMessageDialog(this, "Student already exists.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please enter a student name.");
        }
    }
}