// Represents the window for editing a university’s admission rate and adding new programs
package ui;

import model.*;

import javax.swing.*;
import java.awt.*;

public class EditUniversityWindow extends JDialog {

    private JTextField universityNameField;       // field for entering the university name
    private JTextField newAdmissionRateField;     // field for entering the new admission rate
    private JTextField programNameField;          // field for entering the new program name

    // EFFECTS: constructs the Edit University popup dialog and displays it
    public EditUniversityWindow() {
        setTitle("Edit University");
        setSize(400, 200);
        setLayout(new GridLayout(4, 2));
        setModal(true);
        setLocationRelativeTo(null);

        setupInputFields();
        setupButtons();

        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: sets up the input fields for university editing
    private void setupInputFields() {
        add(new JLabel("University Name:"));
        universityNameField = new JTextField();
        add(universityNameField);

        add(new JLabel("New Admission Rate (%):"));
        newAdmissionRateField = new JTextField();
        add(newAdmissionRateField);

        add(new JLabel("New Program Name:"));
        programNameField = new JTextField();
        add(programNameField);
    }

    // MODIFIES: this
    // EFFECTS: sets up the buttons for saving and closing
    private void setupButtons() {
        JButton updateButton = new JButton("Update");
        updateButton.addActionListener(e -> handleUpdate());
        add(updateButton);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        add(closeButton);
    }

    // MODIFIES: selected university
    // EFFECTS: updates admission rate and adds a new program if valid
    private void handleUpdate() {
        String name = universityNameField.getText();
        University university = findUniversityByName(name);

        if (university != null) {
            try {
                String newRateText = newAdmissionRateField.getText();
                if (!newRateText.isEmpty()) {
                    double rate = Double.parseDouble(newRateText);
                    university.changeAdmissionRate(rate);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid admission rate.");
                return;
            }

            addProgramToUniversity(university);
            JOptionPane.showMessageDialog(this, "University updated successfully.");
        } else {
            JOptionPane.showMessageDialog(this, "University not found.");
        }
    }

    // MODIFIES: university
    // EFFECTS: adds a new program to the university if it doesn't already exist
    private void addProgramToUniversity(University university) {
        String programName = programNameField.getText();
        if (!programName.isEmpty()) {
            boolean added = university.addProgram(programName);
            if (!added) {
                JOptionPane.showMessageDialog(this, "Program already exists.");
            }
        }
    }

    // REQUIRES: university must exist in the global list
    // EFFECTS: finds the university by name
    private University findUniversityByName(String name) {
        for (University u : CollegeStudentAppUI.getuniversityList()) {
            if (u.getName().equalsIgnoreCase(name)) {
                return u;
            }
        }
        return null;
    }
}
