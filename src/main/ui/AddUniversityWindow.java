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

        JButton addUniversityButton = new JButton("Add University");
        addUniversityButton.addActionListener(e -> {
            String name = universityNameField.getText();
            String location = universityLocationField.getText();
            if (!name.isEmpty() && !location.isEmpty()) {
                University university = new University(name, location);
                new CollegeStudentAppUI(false).getuniversityList().add(university);
                JOptionPane.showMessageDialog(this, "University added: " + name);
            } else {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            }
        });
        getCloseButton(addUniversityButton);
    }

    //EFFECTS: Ensures that it closes the window 
    private void getCloseButton(JButton addUniversityButton) {
        add(addUniversityButton);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        add(closeButton);

        setModal(true);
        setVisible(true);
    }
}
