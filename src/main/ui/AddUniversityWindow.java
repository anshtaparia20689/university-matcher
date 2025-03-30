package ui;

import model.University;
import javax.swing.*;
import java.awt.*;

// Represents a window where the user can add universities
public class AddUniversityWindow extends JDialog {
    private JTextField universityNameField; // Field that has the name of the university
    private JTextField universityLocationField; // Field that has the location of the university

    // EFFECTS: constructs the Add University window and runs it
    public AddUniversityWindow() {
        setUp();
        JButton addUniversityButton = new JButton("Add University");
        addUniversityButton.addActionListener(e -> {
            String name = universityNameField.getText();
            String location = universityLocationField.getText();
            if (!name.isEmpty() && !location.isEmpty()) {
                if (checkUniversitySame(name)) {
            
                    University university = new University(name, location);
                    CollegeStudentAppUI.getuniversityList().add(university);
                
                    ImageIcon originalIcon = new ImageIcon("assets/thumbsup.jpg");
                    Image scaledImage = originalIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                    ImageIcon scaledIcon = new ImageIcon(scaledImage);
                
                    validIcon(name, scaledIcon);
                } else {
                    getScaledInvalidIcon(name);
                }          
            } else {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            }
        });
        getCloseButton(addUniversityButton);
    }

    // EFFECTS: Displays a popup with an image indicating the university was successfully added.
    private void validIcon(String name, ImageIcon scaledIcon) {
        JOptionPane.showMessageDialog(this,
                "University added: " + name,
                "Success",
                JOptionPane.INFORMATION_MESSAGE,
                scaledIcon);
    }
    
    // EFFECTS: Returns false if a university with the same name already exists in the list
    //          true otherwise
    private boolean checkUniversitySame(String universityName) {
        for (University u : CollegeStudentAppUI.getuniversityList()) {
            if (u.getName().equalsIgnoreCase(universityName)) {
                return false; 
            }
        }
        return true; 
    }

    // EFFECTS: Displays an error popup with a scaled image indicating the university already exists.
    private void getScaledInvalidIcon(String name) {
        ImageIcon invalidIcon = new ImageIcon("assets/invalid.jpg");
        Image scaledInvalid = invalidIcon.getImage().getScaledInstance(60, 80, Image.SCALE_SMOOTH);
        ImageIcon scaledInvalidIcon = new ImageIcon(scaledInvalid);
         
        JOptionPane.showMessageDialog(this,
                "University already exists: " + name,
                "Invalid Entry",
                JOptionPane.ERROR_MESSAGE,
                scaledInvalidIcon);
    }

    
    // MODIFIES: this
    // EFFECTS: Initializes the input fields and layout for the Add University window.
    private void setUp() {
        setTitle("Add University");
        setSize(400, 200);
        setLayout(new GridLayout(3, 2));
        setLocationRelativeTo(null);

        add(new JLabel("University Name:"));
        universityNameField = new JTextField();
        add(universityNameField);

        add(new JLabel("Location:"));
        universityLocationField = new JTextField();
        add(universityLocationField);
    }

    // EFFECTS: Ensures that it closes the window 
    private void getCloseButton(JButton addUniversityButton) {
        add(addUniversityButton);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        add(closeButton);

        setModal(true);
        setVisible(true);
    }
}
