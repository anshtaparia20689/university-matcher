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
        boolean addMoreUniversities = true;
    
        while (addMoreUniversities) {
            System.out.print("Enter the university's name: ");
            String name = scanner.nextLine();
            System.out.print("Enter the university's location: ");
            String location = scanner.nextLine();
    
            University newUniversity = new University(name, location);
    
            boolean universityExists = false;
            for (University university : listofUniversities) {
                if (university.getName().equalsIgnoreCase(name)) {
                    universityExists = true;
                    break;
                }
            }
    
            if (!universityExists) {
                listofUniversities.add(newUniversity);
                System.out.println(name + " added successfully!");
            } else {
                System.out.println(name + " already exists.");
                return;
            }
            
            System.out.print("Enter the admission rate: ");
            double admissionRate = scanner.nextDouble();
            scanner.nextLine();
            newUniversity.changeAdmissionRate(admissionRate);
    
            System.out.print("Do you want to add another university? (yes/no): ");
            String response = scanner.nextLine().toLowerCase();
            if (!response.equals("yes")) {
                addMoreUniversities = false;
            }
        }
    }

    // EFFECTS: Displays a menu to edit university-related options.
    private void editUniversity() {
        System.out.println("\nWhat would you like to do?");
        System.out.println("1. Add Program to a Specific University");
        System.out.println("2. Add More Univerisites");
        System.out.println("3. Delete Universities");
        System.out.println("4. Edit Admission Rate");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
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

    // MODIFIES: this
    // EFFECTS: Adds a program to a university if it doesn't exist.           
    private void addProgram() {
        boolean addMorePrograms = true;
            
        while (addMorePrograms) {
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
            System.out.println(name + " exists.");

            boolean addMore = true;
            while (addMore) {
                System.out.print("Enter the program name: ");
                String newProgram = scanner.nextLine();

                if (!desiredUniversity.isThereProgram(newProgram)) {
                    desiredUniversity.addProgram(newProgram);
                    System.out.println(newProgram + " has been added to " + name);
                } else {
                    System.out.println(newProgram + " already exists in " + name);
                }

                Program program = new Program(newProgram, desiredUniversity);

                System.out.print("Enter Required Grade For the Program: ");
                double programGrade = scanner.nextDouble();
                scanner.nextLine(); 
                program.setRequirements(programGrade);
                System.out.println("Grade Added");

                System.out.print("Most preferred activity: ");
                String preferredActivity = scanner.nextLine();
                program.setExtracurricularRequirement(preferredActivity);

                boolean addCourseForProgram = true;
                while (addCourseForProgram) {
                    System.out.print("Enter the course subject: ");
                    String subject = scanner.nextLine();
                    boolean addedCourseSuccessfully = program.setCourseRequirements(subject);
                    if (addedCourseSuccessfully) {
                        System.out.println("Course has been added to " + newProgram);
                    } else {
                        System.out.println("Course already exists in " + newProgram);
                    }

                    System.out.print("Do you want to add another course? (yes/no): ");
                    String courseResponse = scanner.nextLine().toLowerCase();
                    if (!courseResponse.equals("yes")) {
                        addCourseForProgram = false;
                    }
                }

                System.out.print("Do you want to add another program to this university? (yes/no): ");
                String programResponse = scanner.nextLine().toLowerCase();
                if (!programResponse.equals("yes")) {
                    addMore = false;
                }
            }
        }

        System.out.print("Do you want to add programs to a different university? (yes/no): ");
        String universityResponse = scanner.nextLine().toLowerCase();
        if (!universityResponse.equals("yes")) {
            addMorePrograms = false;
        }
    }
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

    // EFFECTS: Checks if a student meets program requirements.
    private void checkStudentMeetsProgramRequirements() {
        System.out.print("Enter the student's name: ");
        String studentName = scanner.nextLine();
        Student student = studentList.findStudentByName(studentName);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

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

        System.out.print("Enter the program name: ");
        String programName = scanner.nextLine();

        Program program = desiredUniversity.getProgramByName(programName);
        if (program == null) {
            System.out.println(programName + " doesn't exist in " + universityName);
            return;
        }

        boolean meetsRequirements = student.meetsProgramRequirements(program);
        if (meetsRequirements) {
            System.out.println(studentName + " meets the requirements for " + programName + ".");
        } else {
            System.out.println(studentName + " does not meet the requirements for " + programName + ".");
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
        System.out.println("- Program Choice: " + (student.getProgramChoice() != null ? student.getProgramChoice().getName() : "None"));

        System.out.println("- Desired Universities:");
        for (University university : student.getUniversities()) {
            System.out.println("  - " + university.getName() + " (" + university.getLocation() + ")");
        }

        System.out.println("- Extracurricular Activities:");
        for (Extracurricular activity : student.getExtraCurricular()) {
            System.out.println("  - " + activity.getName() + " (" + activity.getType() + ")");
        }

        System.out.println("- Courses:");
        for (Course course : student.getCourses()) {
            System.out.println("  - " + course.getSubject() + " (Grade: " + course.getGrade() + ")");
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
