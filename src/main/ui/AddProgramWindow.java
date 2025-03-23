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
    }

    // MODIFIES: this
    // EFFECTS: sets up input fields for university and program name
    private void setupInputFields() {
    }

    // MODIFIES: this
    // EFFECTS: sets up buttons for adding and closing the dialog
    private void setupButtons() {
    }

    // MODIFIES: target university
    // EFFECTS: adds a new program to the given university if it exists
    private void handleAddProgram() {
    }

    // EFFECTS: finds the university from the global list by name
    private University findUniversityByName(String name) {
        return null;
    }
}
