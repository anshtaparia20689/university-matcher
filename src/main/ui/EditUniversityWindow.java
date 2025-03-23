package ui;

import model.*;

import javax.swing.*;
import java.awt.*;

// Represents the window for editing a university’s name, location, or admission rate
public class EditUniversityWindow extends JDialog {

    private JTextField universityNameField;       // field for entering the university name
    private JTextField newNameField;              // field for entering the new university name
    private JTextField newLocationField;          // field for entering the new university location
    private JTextField newAdmissionRateField;     // field for entering the new admission rate

    // EFFECTS: constructs the Edit University popup dialog and displays it
    public EditUniversityWindow() {
        setTitle("Edit University");
        setSize(400, 250);
        setLayout(new GridLayout(5, 2));
        setModal(true);
        setLocationRelativeTo(null);

        setupInputFields();
        setupButtons();

        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: sets up the input fields for university editing
    private void setupInputFields() {
        add(new JLabel("Current University Name:"));
        universityNameField = new JTextField();
        add(universityNameField);

        add(new JLabel("New Name:"));
        newNameField = new JTextField();
        add(newNameField);

        add(new JLabel("New Location:"));
        newLocationField = new JTextField();
        add(newLocationField);

        add(new JLabel("New Admission Rate (%):"));
        newAdmissionRateField = new JTextField();
        add(newAdmissionRateField);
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
    // EFFECTS: updates the university information if valid
        private void handleUpdate() {
            String currentName = universityNameField.getText();
            University university = findUniversityByName(currentName);
        
            if (university != null) {
                String newName = newNameField.getText();
                String newLocation = newLocationField.getText();
                String newRateText = newAdmissionRateField.getText();
        
                // Create a new university if name or location is changing
                if (!newName.isEmpty() || !newLocation.isEmpty()) {
                    String finalName = newName.isEmpty() ? university.getName() : newName;
                    String finalLocation = newLocation.isEmpty() ? university.getLocation() : newLocation;
        
                    University newUniversity = new University(finalName, finalLocation);
                    newUniversity.changeAdmissionRate(university.getAdmissionRate());
        
                    for (Program p : university.getPrograms()) {
                        newUniversity.addProgram(p.getName());
                    }
        
                    CollegeStudentAppUI ui = new CollegeStudentAppUI(false);
                    ui.getuniversityList().remove(university);
                    ui.getuniversityList().add(newUniversity);

        
                    university = newUniversity; 
                }
        
                try {
                    if (!newRateText.isEmpty()) {
                        double rate = Double.parseDouble(newRateText);
                        university.changeAdmissionRate(rate);
                    }
                    JOptionPane.showMessageDialog(this, "University updated successfully.");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid admission rate.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "University not found.");
            }
        }
    
    // REQUIRES: university must exist in the global list
    // EFFECTS: finds the university by name
    private University findUniversityByName(String name) {
        for (University u : new CollegeStudentAppUI(false).getuniversityList()) {
            if (u.getName().equalsIgnoreCase(name)) {
                return u;
            }
        }
        return null;
    }
}



