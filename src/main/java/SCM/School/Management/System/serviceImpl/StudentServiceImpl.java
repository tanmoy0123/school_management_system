package SCM.School.Management.System.serviceImpl;

import SCM.School.Management.System.model.Student;
import SCM.School.Management.System.repository.StudentRepository;
import SCM.School.Management.System.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public void saveStudent(Student student) {
        studentRepository.save(student);
    }

    @Override
    public Optional<Student> getStudentById(Long studentId) {
        return studentRepository.findById(studentId);
    }


    @Override
    public Student getStudentByName(String studentName) {
        return studentRepository.findByName(studentName);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

}
