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
    }

    // MODIFIES: this
    // EFFECTS: sets up dropdown, display area, and buttons for selection and closing
    private void setupUI() {
    }

    // EFFECTS: displays the selected student's information in the text area
    private void displayStudentInfo(String studentName) {
    }
}
