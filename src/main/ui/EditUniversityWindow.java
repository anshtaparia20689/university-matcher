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
    }

    // MODIFIES: this
    // EFFECTS: sets up the input fields for university editing
    private void setupInputFields() {
    }

    // MODIFIES: this
    // EFFECTS: sets up the buttons for saving and closing
    private void setupButtons() {
    }

    // MODIFIES: selected university
    // EFFECTS: updates the university information if valid
    private void handleUpdate() {
    }

    // REQUIRES: university must exist in the global list
    // EFFECTS: finds the university by name
    private University findUniversityByName(String name) {
        return null;
    }
}
