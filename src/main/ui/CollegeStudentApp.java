package ui;

import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;

import org.json.JSONObject;

/**
 * Represents the console-based college student application interface (terminal)
 * Allows users (college counselors) to manage students, universities, programs, courses,
 * extracurriculars, and persist/load data from a JSON file.
 */
public class CollegeStudentApp {
    private static final String JSON_STORE = "./data/CollegeStudentApp.json"; //saves data to the CollegeStudentApp
    private StudentList studentList; // studentList holds all the students needed
    private Scanner scanner; // Scans every line
    private List<University> listofUniversities; // holds all the university needed
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    

    // MODIFIES: this
    // EFFECTS: Initializes the student list, scanner, and university list.
    public CollegeStudentApp() throws FileNotFoundException {
        studentList = new StudentList();
        scanner = new Scanner(System.in);
        listofUniversities = new ArrayList<>();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
    }
    

    // EFFECTS: Runs the main application loop with menu options.
    @SuppressWarnings("methodlength")
    public void start() {
        System.out.println("Welcome, College Counselor!");
        boolean running = true;

        while (running) {
            System.out.println("\nWhat would you like to do?");
            System.out.println("1. Add a Student and Their Universities");
            System.out.println("2. Edit Student Record");
            System.out.println("3. Add Univerisites");
            System.out.println("4. Edit Universities");
            System.out.println("5. Save Data");
            System.out.println("6. Load Data");
            System.out.println("7. View");
            System.out.println("8. Exit");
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
                    saveProgram();
                    break; 
                case 6: 
                    loadData();
                    break;
                case 7: 
                    displayMenu();
                    break;
                case 8:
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
    
        getAddMoreUniversities(newStudent);
    }

    // EFFECTS: Prompts the user to enter one or more universities and attempts to add each to the given student.
    private void getAddMoreUniversities(Student newStudent) {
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
        choices();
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
                deleteStudent(); 
                break;
            case 4:
                return;
            default:
                System.out.println("Invalid choice. Please try again.");
        }

    }

    // EFFECTS: provides choices to the user
    private void choices() {
        System.out.println("\nWhat would you like to do?");
        System.out.println("1. Add Courses to a Student");
        System.out.println("2. Add Extracurricular to a Student");
        System.out.println("3. Delete Student");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    // MODIFIES: this
    // EFFECTS: Adds a course to a student's record if it doesn't exist.
    private void addCourseToStudent() {
        
        boolean addMoreCourses = true;

        while (addMoreCourses) {
            Student student = getStudentFromUser();
            if (student == null) {
                continue; // Skip if student not found
            }

            addCourse(student);
            addMoreCourses = promptContinue("Do you want to add another course for a student?");
        }
    }

    // EFFECTS: Prompts user for a student's name and returns the student if found.
    private Student getStudentFromUser() {
        System.out.print("Enter the student's name: ");
        String studentName = scanner.nextLine();
        Student student = studentList.findStudentByName(studentName);

        if (student == null) {
            System.out.println("Student not found.");
        }
        return student;
    }

    // MODIFIES: this
    // EFFECTS: Adds a course to the given student's record.
    private void addCourse(Student student) {
        System.out.print("Enter the course subject: ");
        String subject = scanner.nextLine();
        System.out.print("Enter the course grade: ");
        double grade = scanner.nextDouble();
        scanner.nextLine();

        boolean success = student.addCourse(subject, grade);
        if (success) {
            System.out.println(subject + " added to " + student.getName() + "'s record.");
        } else {
            System.out.println(subject + " already exists for " + student.getName() + ".");
        }
    }


    // MODIFIES: this
    // EFFECTS: Adds an extracurricular activity to a student's record.
    private void addExtracurricularToStudent() {
        boolean addMoreExtracurricular = true;

        while (addMoreExtracurricular) {
            Student student = getStudentFromUser();
            if (student == null) {
                continue; // Skip if student not found
            }

            addExtracurricular(student);
            addMoreExtracurricular = promptContinue("Do you want to add another activity for a student?");
        }
    }

    // MODIFIES: this
    // EFFECTS: Adds an extracurricular activity to the given student.
    private void addExtracurricular(Student student) {
        System.out.print("Enter the extracurricular activity name: ");
        String activityName = scanner.nextLine();
        System.out.print("Enter the activity type (Academic, Sports, Arts, Volunteering, Leadership): ");
        String activityType = scanner.nextLine();

        boolean success = student.addExtraCurricular(activityName, activityType);
        if (success) {
            System.out.println(activityName + " added to " + student.getName() + "'s record.");
        } else {
            System.out.println("Invalid activity type. Please try again.");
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
        boolean addMoreUniversities = true;

        while (addMoreUniversities) {
            University newUniversity = createUniversity();
            if (newUniversity == null) {
                continue; // Skip to next iteration if university exists
            }

            setUniversityAdmissionRate(newUniversity);
            addMoreUniversities = addUniversityCountinue("Do you want to add another university?");
        }
    }

    // EFFECTS: Prompts user for university details and returns a new university if unique.
    private University createUniversity() {
        System.out.print("Enter the university's name: ");
        String name = scanner.nextLine();
        System.out.print("Enter the university's location: ");
        String location = scanner.nextLine();

        if (isUniversityInList(name)) {
            System.out.println(name + " already exists.");
            return null;
        }

        University newUniversity = new University(name, location);
        listofUniversities.add(newUniversity);
        System.out.println(name + " added successfully!");
        return newUniversity;
    }

    // EFFECTS: Checks if a university already exists in the list.
    private boolean isUniversityInList(String name) {
        for (University university : listofUniversities) {
            if (university.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    // MODIFIES: this
    // EFFECTS: Prompts user to set admission rate for a university.
    private void setUniversityAdmissionRate(University university) {
        System.out.print("Enter the admission rate: ");
        double admissionRate = scanner.nextDouble();
        scanner.nextLine();
        university.changeAdmissionRate(admissionRate);
    }

    // EFFECTS: Asks the user if they want to continue an action.
    private boolean addUniversityCountinue(String message) {
        System.out.print(message + " (yes/no): ");
        String response = scanner.nextLine().toLowerCase();
        return response.equals("yes");
    }


    // EFFECTS: Displays a menu to edit university-related options.
    private void editUniversity() {
        universityChoices();
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1:
                addProgram();
                break;
            case 2:
                addUniversity();
                break;
            case 3: 
                deleteUniversity(); 
                break;
            case 4: 
                changeAdmissionRate();
                break;
            case 5: 
                return;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    // EFFECTS: provides university choices to the user
    private void universityChoices() {
        System.out.println("\nWhat would you like to do?");
        System.out.println("1. Add Program to a Specific University");
        System.out.println("2. Add More Univerisites");
        System.out.println("3. Delete Universities");
        System.out.println("4. Edit Admission Rate");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    // MODIFIES: this
    // EFFECTS: Adds a program to a university if it doesn't exist.
    private void addProgram() {
        boolean addMorePrograms = true;

        while (addMorePrograms) {
            University desiredUniversity = getUniversityFromUser();
            if (desiredUniversity == null) {
                System.out.println("University not found.");
                continue;
            }

            boolean addMore = true;
            while (addMore) {
                Program program = createNewProgram(desiredUniversity);
                if (program != null) {
                    addCourseRequirements(program);
                }
                addMore = addUniversityCountinue("Do you want to add another program to this university?");
            }

            addMorePrograms = addUniversityCountinue("Do you want to add programs to a different university?");
        }
    }

    // EFFECTS: Prompts user for a university name and returns the matching university.
    private University getUniversityFromUser() {
        System.out.print("Enter the university's name: ");
        String name = scanner.nextLine();
        for (University university : listofUniversities) {
            if (university.getName().equalsIgnoreCase(name)) {
                System.out.println(name + " exists.");
                return university;
            }
        }
        return null;
    }

    // MODIFIES: this
    // EFFECTS: Creates and adds a new program to the given university.
    private Program createNewProgram(University university) {
        System.out.print("Enter the program name: ");
        String newProgram = scanner.nextLine();

        if (university.isThereProgram(newProgram)) {
            System.out.println(newProgram + " already exists in " + university.getName());
            return null;
        }

        university.addProgram(newProgram);
        System.out.println(newProgram + " has been added to " + university.getName());

        Program program = new Program(newProgram, university);
        setProgramRequirements(program);
        return program;
    }

    // MODIFIES: this
    // EFFECTS: Sets grade and extracurricular requirements for a program.
    private void setProgramRequirements(Program program) {
        System.out.print("Enter Required Grade For the Program: ");
        double programGrade = scanner.nextDouble();
        scanner.nextLine();
        program.setRequirements(programGrade);
        System.out.println("Grade Added");

        System.out.print("Most preferred activity: ");
        String preferredActivity = scanner.nextLine();
        program.setExtracurricularRequirement(preferredActivity);
    }

    // MODIFIES: this
    // EFFECTS: Prompts user to add course requirements to a program.
    private void addCourseRequirements(Program program) {
        boolean addCourseForProgram = true;

        while (addCourseForProgram) {
            System.out.print("Enter the course subject: ");
            String subject = scanner.nextLine();
            boolean addedCourseSuccessfully = program.setCourseRequirements(subject);

            if (addedCourseSuccessfully) {
                System.out.println("Course has been added to " + program.getName());
            } else {
                System.out.println("Course already exists in " + program.getName());
            }

            addCourseForProgram = addUniversityCountinue("Do you want to add another course?");
        }
    }

    // EFFECTS: Asks the user if they want to continue an action.
    private boolean promptContinue(String message) {
        System.out.print(message + " (yes/no): ");
        String response = scanner.nextLine().toLowerCase();
        return response.equals("yes");
    }



    // MODIFIES: this
    // EFFECTS: Removes a university from the list if found.
    private void deleteUniversity() {
        System.out.print("Enter the university's name: ");
        String name = scanner.nextLine();
        University deletedUniversity = null;

        for (University university : listofUniversities) {
            if (university.getName().equalsIgnoreCase(name)) {
                deletedUniversity = university;
                break;
            }
        }
    
        if (deletedUniversity == null) {
            System.out.println(name + " doesn't exist.");
        } else {
            System.out.println(name + " exists.");
        }
        System.out.print("Are you sure? (yes/no): ");
        String response = scanner.nextLine().toLowerCase();
        if (response.equals("yes")) {
            listofUniversities.remove(deletedUniversity);
            System.out.println(name + " has been deleted");
        } else {
            return; 
        }
    }

    // MODIFIES: this
    // EFFECTS: Changes the admission rate of a university if it exists.
    private void changeAdmissionRate() {
        System.out.print("Enter the university's name: ");
        String universityName = scanner.nextLine();
        University desiredUniversity = null;
    
        for (University university : listofUniversities) {
            if (university.getName().equalsIgnoreCase(universityName)) {
                desiredUniversity = university;
                break;
            }
        }
    
        if (desiredUniversity == null) {
            System.out.println(universityName + " doesn't exist.");
            return;
        } else {
            System.out.println(universityName + " exists.");
        }

        System.out.print("Enter the new admission rate: ");
        double admissionRate = scanner.nextDouble();
        scanner.nextLine();
        desiredUniversity.changeAdmissionRate(admissionRate);
        System.err.println("Admission Rate changed to: " + admissionRate);
    }

    // MODIFIES: this
    // EFFECTS: Saves the current state of the application to a JSON file.
    private void saveProgram() {
        try {
            jsonWriter.open();
            jsonWriter.writeAppState(studentList, listofUniversities);  
            jsonWriter.close();
            System.out.println("Saved data to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }
    
    

    // MODIFIES: this
    // EFFECTS: Loads the application state from a JSON file.
    private void loadData() {
        try {
            JSONObject appState = jsonReader.readAppState();
            studentList = jsonReader.readStudentList(appState);
            listofUniversities = jsonReader.readUniversities(appState);
            System.out.println("Loaded from: " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
    
    

    


    // EFFECTS: Displays a menu for viewing students or universities.
    private void displayMenu() {
        while (true) {
            System.out.println("1. View Students");
            System.out.println("2. View Universities");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: 
                    viewAllStudents();
                    break;
                case 2:
                    viewAllUniversities();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // EFFECTS: Displays all students 
    private void viewAllStudents() {
        List<Student> students = studentList.getStudentList();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("List of Students:");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i).getName());
        }

        System.out.print("Enter the number of the student to view details (or 0 to go back): ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice > 0 && choice <= students.size()) {
            viewStudentDetails(students.get(choice - 1));
        } else if (choice != 0) {
            System.out.println("Invalid choice.");
        }
    }

    // EFFECTS: Displays a specific student with all their details.  
    private void viewStudentDetails(Student student) {
        System.out.println("Student Details:");
        System.out.println("- Name: " + student.getName());
        System.out.println("- Grade: " + student.getGrade());
    
        System.out.println("- Desired Universities:");
        for (University university : student.getUniversities()) {
            System.out.println("  - " + university.getName());
        }
    
        System.out.println("- Extracurricular Activities:");
        for (Extracurricular activity : student.getExtraCurricular()) {
            System.out.println("  - " + activity.getName() + "(" + activity.getType() + ")"); 
        }
    
        System.out.println("- Courses:");
        for (Course course : student.getCourses()) {
            System.out.println("  - " + course.getSubject() + "(" + course.getGrade() + ")"); 
        }
    }
    
    

    // EFFECTS: Displays all universities.
    private void viewAllUniversities() {
        List<University> universities = new ArrayList<>(listofUniversities);
        if (universities.isEmpty()) {
            System.out.println("No universities found.");
            return;
        }

        System.out.println("List of Universities:");
        for (int i = 0; i < universities.size(); i++) {
            System.out.println((i + 1) + ". " + universities.get(i).getName());
        }

        System.out.print("Enter the number of the university to view details (or 0 to go back): ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice > 0 && choice <= universities.size()) {
            viewUniversityDetails(universities.get(choice - 1));
        } else if (choice != 0) {
            System.out.println("Invalid choice.");
        }
    }

    // EFFECTS: Displays a specific university with their details.
    private void viewUniversityDetails(University university) {
        System.out.println("University Details:");
        System.out.println("- Name: " + university.getName());
        System.out.println("- Location: " + university.getLocation());
        System.out.println("- Admission Rate: " + university.getAdmissionRate() + "%");

        System.out.println("- Programs Offered:");
        for (Program program : university.getPrograms()) {
            System.out.println("  - " + program.getName());
        }
    }
}
