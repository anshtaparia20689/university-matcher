package model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StudentTest {

    private Student student;
    private Student student2;
    private University testUniversity;
    private University testUniversity2;
    private Course testCourse;
    private Course testCourse2;
    private Program testProgram;
    private Program testProgram2;

    @BeforeEach
    void runBefore() {
        student = new Student("Ansh");
        student2 = new Student("Josh");
        testUniversity = new University("UBC", "Vancouver");
        testUniversity2 = new University("UOFT", "Toronto");
        testCourse = new Course("Math");
        testCourse2 = new Course("Physics");
        testProgram = new Program("Computer Science", testUniversity);
        testProgram2 = new Program("Arts", testUniversity2);
    }

    @Test
    void testConstructor() {
        assertEquals("Ansh", student.getName());
        assertEquals(0.0, student.getGrade(), 0);
        assertEquals(null, student.getProgramChoice());
        assertEquals(0, student.getExtraCurricular().size());
        assertEquals(0, student.getUniversities().size());
        assertEquals(0, student.getCourses().size());
    }

    @Test 
    void testExtraCurricular() {
        assertEquals(0, student.getExtraCurricular().size());
        boolean addedActivity = student.addExtraCurricular("Basketball", "Sports"); 
        assertTrue(addedActivity); 
        assertEquals(1, student.getExtraCurricular().size());

        assertEquals(0, student2.getExtraCurricular().size()); 
        boolean addedSecondActivity = student2.addExtraCurricular("VideoGames", "Entertainment");
        assertFalse(addedSecondActivity); 
        assertEquals(0, student2.getExtraCurricular().size()); 
    }


    @Test
    void testAddUniversity() {
        assertEquals(0, student.getUniversities().size());
        assertTrue(student.addUniversity(testUniversity));
        assertEquals(1, student.getUniversities().size());
        assertFalse(student.addUniversity(testUniversity));
        assertEquals(1, student.getUniversities().size());
        assertTrue(student2.addUniversity(testUniversity));
        assertEquals(1, student2.getUniversities().size());
        assertTrue(student2.addUniversity(testUniversity2));
    }

    @Test
    void testDeleteUniversity() {
        assertEquals(0, student.getUniversities().size());
        assertTrue(student.addUniversity(testUniversity));
        assertEquals(1, student.getUniversities().size());
        assertTrue(student.deleteUniversity(testUniversity));
        assertEquals(0, student.getUniversities().size());
        assertFalse(student.deleteUniversity(testUniversity));
        assertFalse(student.deleteUniversity(testUniversity2));
        assertTrue(student.addUniversity(testUniversity));
        assertTrue(student.addUniversity(testUniversity2));
        assertEquals(2, student.getUniversities().size());
        assertTrue(student.deleteUniversity(testUniversity));
        assertEquals(1, student.getUniversities().size());
        assertTrue(student.getUniversities().contains(testUniversity2));
    }

    @Test
    void testAddCourse() {
        assertEquals(0, student.getCourses().size());
        assertTrue(student.addCourse("Math", 85.0));
        assertEquals(1, student.getCourses().size());
        assertFalse(student.addCourse("Math", 90.0));
        assertEquals(1, student.getCourses().size());
        assertTrue(student.addCourse("Physics", 75.0));
        assertEquals(2, student.getCourses().size());
    }

    @Test
    void testDropCourse() {
        assertFalse(student.dropCourse("Math"));
        student.addCourse("Math", 85.0);
        student.addCourse("Physics", 75.0);
        assertEquals(2, student.getCourses().size());
        assertTrue(student.dropCourse("Math"));
        assertEquals(1, student.getCourses().size());
        assertFalse(student.dropCourse("Math"));
        assertTrue(student.dropCourse("Physics"));
        assertEquals(0, student.getCourses().size());
    }

    @Test
    void testChangeGrade() {
        student.changeGrade(85.0);
        assertEquals(85.0, student.getGrade(), 0);
        student.changeGrade(92.5);
        assertEquals(92.5, student.getGrade(), 0);
    }

    @Test
    void testSetProgramChoice() {
        assertFalse(student.setProgramChoice("Medicine", testUniversity));
        testUniversity.addProgram("Computer Science");
        assertTrue(student.setProgramChoice("Computer Science", testUniversity));
        assertEquals(testProgram.getName(), student.getProgramChoice().getName());
    }

    @Test
    void testMeetsProgramRequirements() {
        student.addCourse("Math", 85.0);
        student.addCourse("Physics", 75.0);
    
        testProgram.setCourseRequirements("Math");
        testProgram.setRequirements(80.0);
        assertTrue(student.meetsProgramRequirements(testProgram));
    
        testProgram.setRequirements(85.0);
        assertFalse(student.meetsProgramRequirements(testProgram));
    
        testProgram2.setCourseRequirements("Biology");
        testProgram2.setRequirements(70.0);
        assertFalse(student.meetsProgramRequirements(testProgram2));
    }

    @Test
    void testCalculateGrade() {
        student.addCourse("Math", 80.0);
        student.addCourse("Physics", 70.0);
        student.calculateGrade();
        assertEquals(75.0, student.getGrade(), 0);
        student.addCourse("Chemistry", 90.0);
        student.calculateGrade();
        assertEquals(80.0, student.getGrade(), 0);
    }

    @Test
    void testCoursesRequired() {
        testProgram.setCourseRequirements("Math");
        testProgram.setCourseRequirements("Physics");
        student.setProgramChoice("Computer Science", testUniversity);
        List<Course> missingCourses = student.coursesRequired(testProgram);
        assertEquals(2, missingCourses.size());
        student.addCourse("Math", 85.0);
        missingCourses = student.coursesRequired(testProgram);
        assertEquals(1, missingCourses.size());
        assertEquals("Physics", missingCourses.get(0).getSubject());
        student.addCourse("Physics", 75.0);
        missingCourses = student.coursesRequired(testProgram);
        assertEquals(0, missingCourses.size());
    }
}


