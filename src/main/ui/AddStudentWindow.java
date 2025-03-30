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

        add(new JLabel("Select University Interested:"));
        universitySelector = new JComboBox<>();
        for (University uni : CollegeStudentAppUI.getuniversityList()) {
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

    // MODIFIES: this
    // EFFECTS: adds a new student and associates them with a university if selected
    private void handleAddStudent() {
        String studentName = studentNameField.getText();
        String selectedUniName = (String) universitySelector.getSelectedItem();
    
        if (!studentName.isEmpty()) {
            if (CollegeStudentAppUI.getStudentList().addStudent(studentName)) {
                Student student = CollegeStudentAppUI.getStudentList().findStudentByName(studentName);
    
                addUniversity(selectedUniName, student);
    
                ImageIcon icon = new ImageIcon("assets/thumbsup.jpg");
                Image scaled = icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                ImageIcon scaledIcon = new ImageIcon(scaled);
    
                JOptionPane.showMessageDialog(this,
                        "Student added: " + studentName,
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE,
                        scaledIcon);
            } else {
                getInvalidIcon(studentName);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please enter a student name.");
        }
    }

    // EFFECTS: Adds the selected university to the given student’s list of universities.
    private void addUniversity(String selectedUniName, Student student) {
        if (selectedUniName != null && student != null) {
            for (University u : CollegeStudentAppUI.getuniversityList()) {
                if (u.getName().equalsIgnoreCase(selectedUniName)) {
                    student.addUniversity(u);
                    break;
                }
            }
        }
    }
    
    // EFFECTS: Displays an error popup with an image indicating the student already exists.
    private void getInvalidIcon(String studentName) {
        ImageIcon invalidIcon = new ImageIcon("assets/invalid.jpg");
        Image scaledInvalid = invalidIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        ImageIcon scaledInvalidIcon = new ImageIcon(scaledInvalid);
   
        JOptionPane.showMessageDialog(this,
                "Student already exists: " + studentName,
                "Invalid Entry",
                JOptionPane.ERROR_MESSAGE,
                scaledInvalidIcon);
    }    
}