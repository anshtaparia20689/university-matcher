package model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StudentListTest {

    private StudentList studentList;
    private Student student1;
    private Student student2;
    private Program program;
    private University university;

    @BeforeEach
    void runBefore() {
        studentList = new StudentList();
        student1 = new Student("Ansh");
        student2 = new Student("Josh");
        university = new University("UBC", "Vancouver");
        program = new Program("Computer Science", university);
    }

    @Test
    void testConstructor() {
        assertEquals(0, studentList.getStudentList().size());
    }

    @Test
    void testAddStudent() {
        assertTrue(studentList.addStudent("Ansh"));
        assertFalse(studentList.addStudent("Ansh"));
        assertTrue(studentList.addStudent("Josh"));
    }

    @Test
    void testRemoveStudent() {
        studentList.addStudent("Ansh");
        studentList.addStudent("Josh");

        assertTrue(studentList.removeStudent("Ansh"));
        assertFalse(studentList.removeStudent("Ansh")); 
        assertTrue(studentList.removeStudent("Josh"));
        assertFalse(studentList.removeStudent("Charlie")); 
    }

    @Test
    void testFindStudentByName() {
        studentList.addStudent("Ansh");
        studentList.addStudent("Josh");

        assertEquals("Ansh", studentList.findStudentByName("Ansh").getName());
        assertEquals("Josh", studentList.findStudentByName("Josh").getName());
        assertNull(studentList.findStudentByName("Charlie")); 
    }

    @Test
    void testGetStudentsMeetingProgramRequirements() {
        
        assertEquals(0, studentList.getStudentsMeetingProgramRequirements(null).size());

        studentList.addStudent("Ansh");
        studentList.addStudent("Josh");
    
        Student student1 = studentList.findStudentByName("Ansh");
        Student student2 = studentList.findStudentByName("Josh");
    
    
        student1.addCourse("Math", 85.0);
        student2.addCourse("Math", 75.0);
    
        program.setCourseRequirements("Math");
        program.setRequirements(80.0);
    
        List<Student> potentialStudents = studentList.getStudentsMeetingProgramRequirements(program);
        assertEquals(1, potentialStudents.size());
        assertEquals("Ansh", potentialStudents.get(0).getName());

        Program newProgram = new Program("Arts", university);
    }

    @Test
    void testGetStudentList() {
        studentList.addStudent("Ansh");
        studentList.addStudent("Josh");

        List<Student> allStudents = studentList.getStudentList();
        assertEquals(2, allStudents.size());
        assertEquals("Ansh", allStudents.get(0).getName());
        assertEquals("Josh", allStudents.get(1).getName());
    }
}