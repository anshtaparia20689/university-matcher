package ui;

import model.*;
import model.Event;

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

/**
 * Represents the console-based college student application interface (UI)
 * Allows users (college counselors) to manage students, universities, programs, courses,
 * extracurriculars, and persist/load data from a JSON file.
 */
public class CollegeStudentAppUI extends JFrame {

    private static StudentList studentList = new StudentList();
    private static List<University> universityList = new ArrayList<>();
    private static final String DATA_FILE = "CollegeStudentApp.json";

    // MODIFIES: this
    // EFFECTS: loads data, initializes the UI, and makes the frame visible
    public CollegeStudentAppUI(boolean loadData) {
        loadStudentData();
        initializeUI();
        setVisible(true);
    }

    public static List<University> getuniversityList() {
        return universityList;
    }

    public static StudentList getStudentList() {
        return studentList; 
    }

    // MODIFIES: this
    // EFFECTS: sets up all components in the main GUI window
    private void initializeUI() {
        setTitle("College Student Application");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(0, 1, 10, 10));
        getContentPane().setBackground(new Color(230, 240, 255));
        setLocationRelativeTo(null);

        add(makeStyledButton("Add Student and Their Universities", e -> new AddStudentWindow()));
        add(makeStyledButton("Edit Student Record", e -> new EditStudentWindow()));
        add(makeStyledButton("Delete Student", e -> new DeleteStudentWindow()));
        add(makeStyledButton("Add Universities", e -> new AddUniversityWindow()));
        add(makeStyledButton("Edit Universities", e -> new EditUniversityWindow()));
        add(makeStyledButton("View Students & Universities", e -> new ViewDataWindow()));
        add(makeStyledButton("View Universities and Programs", e -> new ViewUniversitiesWindow()));
        add(makeStyledButton("Save Data", e ->  { 
            saveStudentData();
            JOptionPane.showMessageDialog(this, "Data Saved");
        }));
        add(makeStyledButton("Exit", e -> {
            eventLog();
            JOptionPane.showMessageDialog(this, "Goodbye!");
            dispose();
        }));
    }

    // EFFECTS: prints out all of the EventLog in the terminal
    private void eventLog() {
        for (Event event : EventLog.getInstance()) {
            System.out.println(event.toString());
        }
    }

    // EFFECTS: creates and returns a styled JButton with given text and action
    private JButton makeStyledButton(String text, ActionListener listener) {
        JButton button = new JButton(text);
        button.setBackground(new Color(173, 216, 230));
        button.setForeground(Color.BLACK);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        button.addActionListener(listener);
        return button;
    }

    // EFFECTS: saves student and university data to a JSON file
    private void saveStudentData() {
        try (FileWriter writer = new FileWriter(DATA_FILE)) {
            JSONObject json = studentList.toJson();
            JSONArray uniArray = new JSONArray();
            for (University uni : universityList) {
                uniArray.put(uni.toJson());
            }
            json.put("universities", uniArray);

            writer.write(json.toString(4));
            System.out.println("Saved data to " + DATA_FILE);
        } catch (IOException e) {
            System.out.println("Failed to save data.");
            e.printStackTrace();
        }
    }

    // MODIFIES: studentList, universityList
    // EFFECTS: loads student and university data from JSON file if it exists
    private void loadStudentData() {
        try {
            String content = new String(Files.readAllBytes(Paths.get(DATA_FILE)));
            JSONObject json = new JSONObject(content);

            studentList.loadFromJson(json);

            universityList.clear();
            if (json.has("universities")) {
                JSONArray uniArray = json.getJSONArray("universities");
                for (int i = 0; i < uniArray.length(); i++) {
                    JSONObject uniJson = uniArray.getJSONObject(i);
                    University uni = University.fromJson(uniJson);
                    universityList.add(uni);
                }
            }

            System.out.println("Loaded data from " + DATA_FILE);
        } catch (IOException e) {
            System.out.println("No saved data found.");
        }
    }
}
