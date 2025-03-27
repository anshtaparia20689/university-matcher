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
    private JList<String> extracurricularTypeList; // field for entering a new extracurricular activity type

    // EFFECTS: constructs the Edit Student popup dialog and displays it
    public EditStudentWindow() {
        setTitle("Edit Student Record");
        setSize(500, 300);
        setLayout(new GridLayout(6, 2));
        setModal(true);
        setLocationRelativeTo(null);

        setupInputFields();
        setupButtons();

        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: sets up the student/course/extracurricular input fields
    public void setupInputFields() {
        add(new JLabel("Student Name:"));
        studentNameField = new JTextField();
        add(studentNameField);

        add(new JLabel("New Course Name:"));
        newCourseField = new JTextField();
        add(newCourseField);

        add(new JLabel("New Grade:"));
        newGradeField = new JTextField();
        add(newGradeField);

        add(new JLabel("Extracurricular Name:"));
        extracurricularNameField = new JTextField();
        add(extracurricularNameField);

        add(new JLabel("Extracurricular Type:"));
        String[] extracurricularTypes = {"Academic", "Sports", "Arts", "Volunteering", "Leadership"};
        extracurricularTypeList = new JList<>(extracurricularTypes);
        extracurricularTypeList.setVisibleRowCount(3);
        JScrollPane scrollPane = new JScrollPane(extracurricularTypeList);
        add(scrollPane);
    }

    // MODIFIES: this
    // EFFECTS: sets up the Update and Close buttons with their listeners
    public void setupButtons() {
        JButton updateButton = new JButton("Update");
        updateButton.addActionListener(e -> handleUpdate());
        add(updateButton);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        add(closeButton);
    }

    // MODIFIES: this
    // EFFECTS: updates course and extracurricular data for the student if found
    public void handleUpdate() {
        String name = studentNameField.getText();
        String course = newCourseField.getText();
        String extraName = extracurricularNameField.getText();
        String extraType = extracurricularTypeList.getSelectedValue();

        Student student = CollegeStudentAppUI.getStudentList().findStudentByName(name);
        if (student != null) {
            try {
                double grade = Double.parseDouble(newGradeField.getText());
                student.addCourse(course, grade);
                updateExtracurricular(student, extraName, extraType);
                JOptionPane.showMessageDialog(this, "Student record updated.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid grade value.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Student not found.");
        }
    }

    // MODIFIES: this
    // EFFECTS: adds extracurricular to student if valid
    private void updateExtracurricular(Student student, String name, String type) {
        if (!name.isEmpty() && !type.isEmpty()) {
            boolean added = student.addExtraCurricular(name, type);
            if (!added) {
                JOptionPane.showMessageDialog(this, "Invalid extracurricular type.");
            }
        }
    }
}
