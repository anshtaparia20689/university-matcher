package ui;

import model.*;

import javax.swing.*;
import java.awt.*;

// Represents the window for editing a student’s academic and extracurricular information
public class EditStudentWindow extends JDialog {

    private JTextField studentNameField;           // field for entering the student's name
    private JTextField newCourseField;             // field for entering a new course name
    private JTextField newGradeField;              // field for entering a new course grade
    private JTextField extracurricularNameField;   // field for entering a new extracurricular activity name
    private JTextField extracurricularTypeField;   // field for entering a new extracurricular activity type

    // EFFECTS: constructs the Edit Student popup dialog and displays it
    public EditStudentWindow() {
    }

    // MODIFIES: this
    // EFFECTS: sets up the student/course/extracurricular input fields
    private void setupInputFields() {
    }

    // MODIFIES: this
    // EFFECTS: sets up the Update and Close buttons with their listeners
    private void setupButtons() {
    }

    // MODIFIES: student object in student list
    // EFFECTS: updates course and extracurricular data for the student if found
    private void handleUpdate() {
    }

    // MODIFIES: student
    // EFFECTS: adds extracurricular to student if valid
    private void updateExtracurricular(Student student, String name, String type) {
    }
}
