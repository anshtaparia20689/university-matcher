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


    @Test
    void testFromJsonWithNoCoursesOrExtracurriculars() {
        JSONObject json = new JSONObject();
        json.put("name", "Josh");
        json.put("courses", new JSONArray());
        json.put("extracurriculars", new JSONArray());

        Student student = Student.fromJson(json);

        assertEquals("Josh", student.getName());
        assertTrue(student.getCourses().isEmpty());
        assertTrue(student.getExtraCurricular().isEmpty());
    }
    @Test
    void testLoadFromJson() {
        JSONObject json = new JSONObject();

        JSONArray studentsArray = new JSONArray();

        JSONObject student1 = new JSONObject();
        student1.put("name", "Alice");
        JSONArray courses1 = new JSONArray();
        JSONObject course1 = new JSONObject();
        course1.put("subject", "Math");
        course1.put("grade", 90);
        courses1.put(course1);
        student1.put("courses", courses1);
        student1.put("extracurriculars", new JSONArray());

        JSONObject student2 = new JSONObject();
        student2.put("name", "Bob");
        student2.put("courses", new JSONArray());
        JSONArray extras2 = new JSONArray();
        JSONObject extra = new JSONObject();
        extra.put("name", "Debate Club");
        extra.put("type", "Club");
        extras2.put(extra);
        student2.put("extracurriculars", extras2);

        studentsArray.put(student1);
        studentsArray.put(student2);
        json.put("students", studentsArray);

        StudentList list = new StudentList();
        list.loadFromJson(json);

        assertEquals(2, list.getStudentList().size());

        Student s1 = list.findStudentByName("Alice");
        assertNotNull(s1);
        assertEquals(1, s1.getCourses().size());
        assertEquals("Math", s1.getCourses().get(0).getSubject());

        Student s2 = list.findStudentByName("Bob");
        assertNotNull(s2);
    }

}