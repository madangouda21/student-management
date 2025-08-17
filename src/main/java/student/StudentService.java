package student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get one student by ID
    public Optional<Student> getStudentById(String id) {
        return studentRepository.findById(id);
    }

    // Add or update student
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // Delete student
    public void deleteStudent(String id) {
        studentRepository.deleteById(id);
    }
}