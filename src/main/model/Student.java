package model;

import java.util.ArrayList;
import java.util.List;

public class Student {

    private String name; // name of the student
    private double grade; // grade of the student
    private Program setProgram; // desired program that student wants to get to
    private List<University> listofUniversities; // universities that the student wants to get into
    private List<Extracurricular> listofExtracurriculars; // extracurriculars that the student has
    private List<Course> listofCourses; // courses that the student is taking 



    /*
     * REQUIRES: name has a non-zero length
     * EFFECTS: name of student is set to name;
     *          if grade >= 0 then the student's grade is set to grade,
     *          otherwise the grade is set to zero.
     */

    public Student(String name) {
        this.name = name; 
<<<<<<< HEAD
        this.grade = 0;
=======
        this.grade = 0.0;
>>>>>>> a3bdff1 (Added Tests for Student Class)
        this.setProgram = null;  
        listofCourses = new ArrayList<Course>();
        listofUniversities = new ArrayList<University>();
        listofExtracurriculars = new ArrayList<Extracurricular>();
        
    }

    // MODIFIES: this 
    // EFFECTS: Adds an extracurricular to a list of extracurricular
    public boolean addExtraCurricular(String name, String type) {
        Extracurricular newExtracurricular = new Extracurricular(name, type); 
        if (newExtracurricular.isValidActivity()) {
            listofExtracurriculars.add(newExtracurricular); 
            return true; 
        }
            return false; 
    
    }

<<<<<<< HEAD
    // MODIFIES: this
    // EFFECTS: Adds an university with a unique name to a list of universities 
    public boolean addUniversity(University newUniversity) {
        for (University university: listofUniversities) {
            if (!(university.equals(newUniversity))) {
                listofUniversities.add(newUniversity);
                return true; 
            }
        }
        return false; 
        
    }

    // MODIFIES: this
    // EFFECTS: Adds an university with a unique name to a list of universities 
    public boolean addCourse(String subject, double grade) {
        for (Course course: listofCourses) {
            Course newCourse = new Course(subject);
            if (!(course.equals(newCourse))) {
                listofCourses.add(newCourse);
                newCourse.setGrade(grade);
                return true; 
            }
        }
        return false; 
        
    }
=======


    // MODIFIES: this
    // EFFECTS: Adds an university with a unique name to a list of universities 
    public boolean addUniversity(University newUniversity) {
        if (!listofUniversities.contains(newUniversity)) { 
            listofUniversities.add(newUniversity);
            return true;
        }
        return false;
    }

    // MODIFIES: this
    // EFFECTS: Deletes a university of the list
    public boolean deleteUniversity(University deleteUniversity) {
        if (listofUniversities.contains(deleteUniversity)) { 
            listofUniversities.remove(deleteUniversity);
            return true;
        }
        return false;
    }


    // MODIFIES: this
    // EFFECTS: Adds an university with a unique name to a list of universities 
    public boolean addCourse(String subject, double grade) {
        for (Course course : listofCourses) {
            if (course.getSubject().equals(subject)) {
                return false; 
            }
        }
    
        Course newCourse = new Course(subject);
        newCourse.setGrade(grade);
        listofCourses.add(newCourse);
        return true;
    }

    
    // MODIFIES: this 
    // EFFECTS: Drops a course from the listofCourses that the student is taking
    public boolean dropCourse(String droppedSubject) {
        for (Course course : listofCourses) {
            String courseName = course.getSubject();

            if (courseName.equals(droppedSubject)) {
                listofCourses.remove(course); 
                return true; 
            }

    }
    return false; 
}

>>>>>>> a3bdff1 (Added Tests for Student Class)
    // REQUIRES: newGrade > 0.0
    // MODIFIES: this 
    // EFFECTS: Changes the grade of the student 
    public void changeGrade(double newGrade) {
        this.grade = newGrade; 
        
    }

    // MODIFIES: this 
    // EFFECTS: sets a program choice that is valid in the university
    public boolean setProgramChoice(String program, University university) {
        Program newProgram = new Program(program, university);
        
        if (university.isThereProgram(program)) {
            this.setProgram = newProgram;
            return true; 
        }
        return false; 

    }
    // REQUIRES: program is already a valid program; 
    // EFFECTS: ensures that the student meets a requirement of a certain program
    public boolean meetsProgramRequirements(Program program) {
<<<<<<< HEAD
        boolean courseFullfilled = false; 
        for (Course course : listofCourses) {
            if (course.getSubject() == program.getRequiredCourse()) {
                courseFullfilled = true; 
            }
        }
        if (grade >= program.getRequiredGrade() && courseFullfilled) {
            return true;

        }

        return false;

    }

    // REQUIRES: All course grades to be >= 0.0
    // MODIFIES: this
    // EFFECTS: calculates the average grade of all of the students courses 
    public void calculateGrade() {
        double total = 0; 
        int count = 0; 
        double average = 0;

        for (Course course: listofCourses) {
            double courseGrade = course.getGrade();
            total += courseGrade;
            count++;
        }
        average = (total/count);
        this.grade = average; 
=======
        List<Course> requiredCourses = program.getRequiredCourses();
        for (Course requiredCourse : requiredCourses) {
            boolean hasCourse = false;
            for (Course studentCourse : listofCourses) {
                if (studentCourse.getSubject().equals(requiredCourse.getSubject())) {
                    hasCourse = true;
                    break;
                }
            }
            if (!hasCourse) {
                return false; 
            }
        }
        double averageGrade = this.calculateGrade();
        return (averageGrade >= program.getRequiredGrade());
    }


    // REQUIRES: All course grades to be >= 0.0
    // MODIFIES: this
    // EFFECTS: calculates the average grade of all of the students courses 
    public double calculateGrade() {
        double total = 0.0; 
        int count = 0; 
        double averageGrade = 0; 
        for (Course course : listofCourses) {
            total += course.getGrade();
            count++;
        }
        averageGrade = (total/count); 
        this.grade = averageGrade; 
        return averageGrade;
>>>>>>> a3bdff1 (Added Tests for Student Class)
    }

    // REQUIRES: a valid program from the university 
    // EFFECTS: returns a list of courses needed to enter a given program 
    public List<Course> coursesRequired(Program program) {
<<<<<<< HEAD
        return null; 
=======
        List<Course> requiredCourses = program.getRequiredCourses();
        List<Course> missingCourses = new ArrayList<>();
    
        for (Course requiredCourse : requiredCourses) {
            boolean hasCourse = false;
            for (Course studentCourse : listofCourses) {
                if (studentCourse.getSubject().equals(requiredCourse.getSubject())) {
                    hasCourse = true;
                    break;
                }
            }
            if (!hasCourse) {
                missingCourses.add(requiredCourse);
            }
        }
        return missingCourses;
>>>>>>> a3bdff1 (Added Tests for Student Class)
    }
    
    public String getName() {
        return name; 
    }

    public double getGrade() {
        return grade;
    }

    public List<University> getUniversities() {
        return new ArrayList<>(listofUniversities); 

    }

    public List<Extracurricular> getExtraCurricular() {
        return new ArrayList<>(listofExtracurriculars); 

    }

    public List<Course> getCourses() {
        return new ArrayList<>(listofCourses);  
    }

    public Program getProgramChoice() {
        return setProgram;
    }


     
 }
