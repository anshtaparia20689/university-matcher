package ui;

import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            int choice = JOptionPane.showOptionDialog(
                    null,
                    "Do you want to start a new program or load previous data?",
                    "Welcome to College App",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    new String[]{"Start New Program", "Load Saved Data"},
                    "Load Saved Data"
            );

            boolean startFresh = (choice == JOptionPane.YES_OPTION);

            if (startFresh) {
                // Write empty JSON to file
                String emptyJson = "{\n" +
                        "  \"students\": [],\n" +
                        "  \"courses\": [],\n" +
                        "  \"universities\": [],\n" +
                        "  \"programs\": [],\n" +
                        "  \"extracurriculars\": []\n" +
                        "}";

                try (FileWriter writer = new FileWriter("CollegeStudentApp.json")) {
                    writer.write(emptyJson);
                    System.out.println("Reset CollegeStudentApp.json with empty structure.");
                } catch (IOException e) {
                    System.out.println("Failed to reset JSON file.");
                    e.printStackTrace();
                }
            }

            // Launch UI (load data if not starting fresh)
            new CollegeStudentAppUI(!startFresh);
        });
    }
}
