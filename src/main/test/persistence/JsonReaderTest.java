package test.persistence;

import model.Student;
import model.StudentList;
import model.University;
import persistence.JsonReader;
import model.Program;

import org.json.JSONObject;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            StudentList studentList = reader.readStudentList(reader.readAppState());
            fail("IOException expected");
        } catch (IOException e) {
            // Test passes because the file does not exist
        }
    }

    @Test
    void testReaderEmptyCollegeApp() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyCollegeAppProgram.json");
        try {
            JSONObject jsonObject = reader.readAppState();
            StudentList studentList = reader.readStudentList(jsonObject);
            List<University> universities = reader.readUniversities(jsonObject);
            assertEquals(0, studentList.getStudentList().size());
            assertEquals(0, universities.size());
        } catch (IOException e) {
            fail("IOException: Unable to read empty JSON file.");
        }
    }    
    
    @Test
    void testReaderUniversities() {
        JsonReader reader = new JsonReader("./data/testReaderUniversities.json");
        try {
            JSONObject jsonObject = reader.readAppState();
            List<University> universities = reader.readUniversities(jsonObject);
            assertEquals(2, universities.size());
            checkUniversity("UBC", "Vancouver", universities.get(0));
            checkUniversity("SFU", "Burnaby", universities.get(1));
        } catch (IOException e) {
            fail("IOException: Unable to read JSON file with universities.");
        }
    }

    
    
    
    @Test
    void testReaderPrograms() {
        JsonReader reader = new JsonReader("./data/testReaderPrograms.json");
        try {
            JSONObject jsonObject = reader.readAppState();
            List<University> universities = reader.readUniversities(jsonObject);
            assertEquals(1, universities.size());
            University ubc = universities.get(0);
            assertEquals(2, ubc.getPrograms().size());
        } catch (IOException e) {
            fail("IOException: Unable to read JSON file with programs.");
        }
    }

    @Test
    void testReaderCourses() {
        JsonReader reader = new JsonReader("./data/testReaderCourses.json");
        try {
            JSONObject jsonObject = reader.readAppState();
            StudentList studentList = reader.readStudentList(jsonObject);
            List<Student> students = studentList.getStudentList();
            assertEquals(0, students.size()); 
        } catch (IOException e) {
            fail("IOException: Unable to read JSON file with courses.");
        }
    }

    @Test
    void testReaderExtracurriculars() {
        JsonReader reader = new JsonReader("./data/testReaderExtracurriculars.json");
        try {
            JSONObject jsonObject = reader.readAppState();
            StudentList studentList = reader.readStudentList(jsonObject);
            List<Student> students = studentList.getStudentList();
            assertEquals(0, students.size()); // No students in this JSON
        } catch (IOException e) {
            fail("IOException: Unable to read JSON file with extracurriculars.");
        }   
    }

    @Test
    void testReaderStudentWithUniversitiesCoursesExtracurriculars() {
        JsonReader reader = new JsonReader("./data/testReaderStudentWithUniversitiesCoursesExtracurriculars.json");
        try {
            JSONObject jsonObject = reader.readAppState();
            StudentList studentList = reader.readStudentList(jsonObject);
            List<Student> students = studentList.getStudentList();
            assertEquals(1, students.size());
            Student student = students.get(0);
            checkStudent("John Doe", 85.0, student);
            assertEquals(2, student.getUniversities().size());
            checkUniversity("UBC", "Vancouver", student.getUniversities().get(0));
            checkUniversity("SFU", "Burnaby", student.getUniversities().get(1));
            assertEquals(1, student.getCourses().size());
            checkCourse("Math", 90.0, student.getCourses().get(0));
            assertEquals(1, student.getExtraCurricular().size());
            checkExtracurricular("Basketball", "Sports", student.getExtraCurricular().get(0));
        } catch (IOException e) {
            fail("IOException: Unable to read JSON file.");
        }
    }

    @Test
    void testReaderProgramWithRequiredCourses() {
        JsonReader reader = new JsonReader("./data/testReaderProgramWithRequiredCourses.json");
        try {
            JSONObject jsonObject = reader.readAppState();
            List<University> universities = reader.readUniversities(jsonObject);
            assertEquals(1, universities.size());

            University ubc = universities.get(0);
            assertEquals(1, ubc.getPrograms().size());

            Program program = ubc.getPrograms().get(0);
            assertEquals("Computer Science", program.getName());
        } catch (IOException e) {
            fail("IOException: Unable to read JSON file with program and required courses.");
        }
    }
}
