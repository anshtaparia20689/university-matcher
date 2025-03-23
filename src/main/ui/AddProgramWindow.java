package ui;

import model.*;

import javax.swing.*;
import java.awt.*;

// Represents the window that allows adding a new program to an existing university
public class AddProgramWindow extends JDialog {

    private JTextField universityNameField;   // field for entering the university name
    private JTextField newProgramField;        // field for entering the new program name

    // EFFECTS: constructs the Add Program popup dialog and displays it
    public AddProgramWindow() {
        setTitle("Add Program");
        setSize(400, 200);
        setLayout(new GridLayout(3, 2));
        setModal(true);
        setLocationRelativeTo(null);

        setupInputFields();
        setupButtons();

        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: sets up input fields for university and program name
    private void setupInputFields() {
        add(new JLabel("University Name:"));
        universityNameField = new JTextField();
        add(universityNameField);

        add(new JLabel("New Program Name:"));
        newProgramField = new JTextField();
        add(newProgramField);
    }

    // MODIFIES: this
    // EFFECTS: sets up buttons for adding and closing the dialog
    private void setupButtons() {
        JButton addButton = new JButton("Add Program");
        addButton.addActionListener(e -> handleAddProgram());
        add(addButton);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        add(closeButton);
    }

    // MODIFIES: target university
    // EFFECTS: adds a new program to the given university if it exists
    private void handleAddProgram() {
        String uniName = universityNameField.getText();
        String progName = newProgramField.getText();

        University university = findUniversityByName(uniName);
        if (university != null) {
            boolean added = university.addProgram(progName);
            if (added) {
                JOptionPane.showMessageDialog(this, "Program added to " + uniName);
            } else {
                JOptionPane.showMessageDialog(this, "Program already exists at " + uniName);
            }
        } else {
            JOptionPane.showMessageDialog(this, "University not found.");
        }
    }

    // EFFECTS: finds the university from the global list by name
    private University findUniversityByName(String name) {
        for (University u : new CollegeStudentAppUI(false).getuniversityList()) {
            if (u.getName().equalsIgnoreCase(name)) {
                return u;
            }
        }
        return null;
    }
}
