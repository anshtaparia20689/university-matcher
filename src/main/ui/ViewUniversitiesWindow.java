package ui;

import model.*;

import javax.swing.*;
import java.awt.*;

// Represents the window that displays all universities and their offered programs
public class ViewUniversitiesWindow extends JDialog {

    private JTextArea displayArea; // area for displaying university and program information

    // EFFECTS: constructs the window and displays the list of universities and their programs
    public ViewUniversitiesWindow() {
        setTitle("View Universities and Programs");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setupUI();
        loadUniversities();
        setModal(true);
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: sets up the UI layout and components
    private void setupUI() {
        setLayout(new BorderLayout());
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        add(scrollPane, BorderLayout.CENTER);
    }

    // MODIFIES: this
    // EFFECTS: loads university and program data into the display area
    private void loadUniversities() {
        StringBuilder sb = new StringBuilder();
        for (University u : CollegeStudentAppUI.getuniversityList())        {
            sb.append("University: ").append(u.getName())
              .append(" (Location: ").append(u.getLocation()).append(")\n");
            for (Program p : u.getPrograms()) {
                sb.append("   - Program: ").append(p.getName()).append("\n");
            }
            sb.append("Admission Rate: ").append(u.getAdmissionRate());
            sb.append("\n");
        }
        displayArea.setText(sb.toString());
    }
}
