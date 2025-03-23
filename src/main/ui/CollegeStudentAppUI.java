package ui;

import model.*;
import org.json.JSONArray;
import org.json.JSONObject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

// EFFECTS: Represents the main GUI interface for the College Student Application

public class CollegeStudentAppUI extends JFrame {

    public static StudentList studentList = new StudentList();
    public static List<University> universityList = new ArrayList<>();
    private static final String DATA_FILE = "CollegeStudentApp.json";

    // EFFECTS: initializes UI and optionally loads saved data
    public CollegeStudentAppUI(boolean loadData) {

    }

    // EFFECTS: creates and displays the main window UI
    private void initializeUI() {
    }

    // EFFECTS: creates a styled JButton with a given label and action
    private JButton makeStyledButton(String text, ActionListener listener) {
        return null;
    }

    // EFFECTS: saves current student and university data to file
    private void saveStudentData() {
    }

    // MODIFIES: this
    // EFFECTS: loads student and university data from file if it exists
    private void loadStudentData() {
    }
} 
