package ui;

import model.*;
import java.util.*;

public class CollegeStudentApp {
    private StudentList studentList; // studentList holds all the students needed
    private Scanner scanner; // Scans every line
    private List<University> listofUniversities; // holds all the university needed

    // MODIFIES: this
    // EFFECTS: Initializes the student list, scanner, and university list.
    public CollegeStudentApp() {
        studentList = new StudentList();
        scanner = new Scanner(System.in);
        listofUniversities = new ArrayList<>();
    }
    // EFFECTS: Runs the main application loop with menu options.
    public void start() {
        System.out.println("Welcome, College Counselor!");
        boolean running = true;

        while (running) {
            System.out.println("\nWhat would you like to do?");
            System.out.println("1. Add a Student and Their Universities");
            System.out.println("2. Edit Student Record");
            System.out.println("3. Add Univerisites");
            System.out.println("4. Edit Universities");
            System.out.println("5. Check if a Student Meets Program Requirements");
            System.out.println("6. View");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    editStudent();
                    break;
                case 3: 
                    addUniversity();
                    break;
                case 4:
                    editUniversity();
                    break;
                case 5:
                    checkStudentMeetsProgramRequirements();
                    break;
                case 6:
                    displayMenu();
                    break;
                case 7:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: Adds a student and allows assigning universities.
    private void addStudent() {
        System.out.print("Enter the student's name: ");
        String name = scanner.nextLine();
    
        boolean success = studentList.addStudent(name);

        Student newStudent = studentList.findStudentByName(name);
        if (newStudent == null) {
            System.out.println("Error: Student not found in the list.");
            return;
        }
        
        if (success) {
            System.out.println("Student " + name + " added successfully!");
        } else {
            System.out.println("Student " + name + " already exists.");
            return; 
        }
    
        boolean addMoreUniversities = true;
        while (addMoreUniversities) {
            System.out.print("Enter a desired university for the student: ");
            String universityName = scanner.nextLine();
            System.out.print("Where is it located: ");
            String location = scanner.nextLine();
    
            University newUniversity = new University(universityName, location);
            boolean universityAdded = newStudent.addUniversity(newUniversity);
    
            if (universityAdded) {
                System.out.println(universityName + " added successfully!");
            } else {
                System.out.println(universityName + " already exists.");
            }
    
            System.out.print("Do you want to add another university for the student? (yes/no): ");
            String response = scanner.nextLine().toLowerCase();
            if (!response.equals("yes")) {
                addMoreUniversities = false;
            }
        }
    }

    // EFFECTS: Displays menu options for editing a student record.
    private void editStudent() {
        System.out.println("\nWhat would you like to do?");
        System.out.println("1. Add Courses to a Student");
        System.out.println("2. Add Extracurricular to a Student");
        System.out.println("3. Add Program to a Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    addCourseToStudent();
                    break;
                case 2:
                    addExtracurricularToStudent();
                    break;
                case 3: 
                    setStudentProgramChoice();
                    break;
                case 4: 
                    deleteStudent(); 
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
                }

    }
    // MODIFIES: this
    // EFFECTS: Adds a course to a student's record if it doesn't exist.
    private void addCourseToStudent() {
        boolean addMoreCourses = true; 
        while (addMoreCourses) {
        System.out.print("Enter the student's name: ");
        String studentName = scanner.nextLine();
        Student student = studentList.findStudentByName(studentName);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter the course subject: ");
        String subject = scanner.nextLine();
        System.out.print("Enter the course grade: ");
        double grade = scanner.nextDouble();
        scanner.nextLine(); 

        boolean success = student.addCourse(subject, grade);
        if (success) {
            System.out.println(subject + " added to " + studentName + "'s record.");
        } else {
            System.out.println(subject + " already exists for " + studentName + ".");
        }
        System.out.print("Do you want to add another course for a student? (yes/no): ");
            String response = scanner.nextLine().toLowerCase();
            if (!response.equals("yes")) {
                addMoreCourses = false;
            }
        }
    }
    // MODIFIES: this
    // EFFECTS: Adds an extracurricular activity to a student's record.
    private void addExtracurricularToStudent() {
        boolean addMoreExtracurricular = true;
        while (addMoreExtracurricular) {
        System.out.print("Enter the student's name: ");
        String studentName = scanner.nextLine();
        Student student = studentList.findStudentByName(studentName);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter the extracurricular activity name: ");
        String activityName = scanner.nextLine();
        System.out.print("Enter the activity type (Academic, Sports, Arts, Volunteering, Leadership): ");
        String activityType = scanner.nextLine();

        boolean success = student.addExtraCurricular(activityName, activityType);
        if (success) {
            System.out.println(activityName + " added to " + studentName + "'s record.");
        } else {
            System.out.println("Invalid activity type. Please try again.");
        }
        System.out.print("Do you want to add another extracurricular activity for a student? (yes/no): ");
            String response = scanner.nextLine().toLowerCase();
            if (!response.equals("yes")) {
                addMoreExtracurricular = false;
            }
        }

    }
    // MODIFIES: this
    // EFFECTS: Sets the student's program choice if the university exists.
    private void setStudentProgramChoice() {
        System.out.print("Enter the student's name: ");
        String studentName = scanner.nextLine();
        Student student = studentList.findStudentByName(studentName);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter the university's name: ");
            String name = scanner.nextLine();
            University desiredUniversity = null;

            for (University university : listofUniversities) {
                if (university.getName().equalsIgnoreCase(name)) {
                    desiredUniversity = university;
                    break;
                }
            }

            if (desiredUniversity == null) {
                System.out.println(name + " doesn't exist.");
            } else {
                System.out.println(name + " exists."); }

        System.out.print("Enter the program name: ");
        String programName = scanner.nextLine();

        boolean success = student.setProgramChoice(programName, desiredUniversity);
        if (success) {
            System.out.println(programName + " in " + name + " is set as " + studentName + "'s choice.");
        } else {
            System.out.println(programName + " does not exist at " + name + ".");
        }
    }

// MODIFIES: this
// EFFECTS: Removes a student from the student list if found.
private void deleteStudent() {
    System.out.print("Enter the student's name: ");
    String studentName = scanner.nextLine();
    System.out.print("Are you sure? (yes/no): ");
    String response = scanner.nextLine().toLowerCase();
    if (response.equals("yes")) {
        studentList.removeStudent(studentName);
        System.out.println(studentName + " has been deleted");
    } else {
        return; 
        }
    }

    // MODIFIES: this
    // EFFECTS: Adds a university to the list if it doesn't exist.
    private void addUniversity() {
        // stub
    }

    // EFFECTS: Displays a menu to edit university-related options.
    private void editUniversity() {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: Adds a program to a university if it doesn't exist.
    private void addProgram() {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: Removes a university from the list if found.
    private void deleteUniversity() {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: Changes the admission rate of a university if it exists.
    private void changeAdmissionRate() {
        // stub
    }

    // EFFECTS: Checks if a student meets program requirements.
    private void checkStudentMeetsProgramRequirements() {
        // stub
    }

    // EFFECTS: Displays a menu for viewing students or universities.
    private void displayMenu() {
        // stub
    }

    // EFFECTS: Displays all students.
    private void viewAllStudents() {
        // stub
    }

    // EFFECTS: Displays a specific student with all their details.
    private void viewStudentDetails(Student student) {
        // stub
    }

    // EFFECTS: Displays all universities.
    private void viewAllUniversities() {
        // stub
    }

    // EFFECTS: Displays a specific university with their details.
    private void viewUniversityDetails(University university) {
        // stub
    }
}