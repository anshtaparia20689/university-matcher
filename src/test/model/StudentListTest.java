package model;

import static org.junit.jupiter.api.Assertions.*;

import org.json.JSONArray;
import org.json.JSONObject;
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
    void testToJson() {
    StudentList studentList = new StudentList();
    studentList.addStudent("Frank");

    JSONObject json = studentList.toJson();
    JSONArray studentsArray = json.getJSONArray("students");
    assertEquals(1, studentsArray.length());
}

}