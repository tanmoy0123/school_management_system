package SCM.School.Management.System.serviceImpl;

import SCM.School.Management.System.model.Teacher;
import SCM.School.Management.System.repository.TeacherAssignmentRepository;
import SCM.School.Management.System.repository.TeacherRepository;
import SCM.School.Management.System.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;
//    private TeacherClassAssignmentRepository repository;

    public TeacherServiceImpl(TeacherRepository teacherRepository, TeacherAssignmentRepository repository) {
        this.teacherRepository = teacherRepository;
//        this.repository = repository;
    }

    @Override
    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAllActiveTeachers();
    }

    @Override
    public Teacher getTeacherById(Long id) {
        return teacherRepository.findById(id).orElse(null); // Return null if teacher not found
    }

    @Override
    public Teacher saveTeacher(Teacher teacher) {
        teacher.setActiveStatus(1);
        return teacherRepository.save(teacher); // Saves a new teacher or updates an existing one
    }

    @Override
    public void deleteTeacher(Long id) {
        Teacher teacher = teacherRepository.findById(id).orElse(null);
        if (teacher != null){
            teacher.setActiveStatus(0);
            teacherRepository.save(teacher);
        }
    }

    //Custom Updating
    @Override
    public Teacher editTeacher(Teacher teacher,Long teacherId) {
        Teacher teacherFromDB = teacherRepository.findById(teacherId).orElse(null);

        teacherFromDB.setName(teacher.getName());

        teacherFromDB.setFathersName(teacher.getFathersName());
        teacherFromDB.setMothersName(teacher.getMothersName());
        teacherFromDB.setEmail(teacher.getEmail());
        teacherFromDB.setAcademicBackground(teacher.getAcademicBackground());
        teacherFromDB.setAge(teacher.getAge());
        teacherFromDB.setNationality(teacher.getNationality());
        teacherFromDB.setPhoneNumber(teacher.getPhoneNumber());
        teacherFromDB.setReligion(teacher.getReligion());
        teacherFromDB.setDob(teacher.getDob());

        teacherRepository.save(teacherFromDB);
        return teacherFromDB;
    }


//    public List<TeacherAssignment> getAllAssignments() {
//        return repository.findAll();
//    }
//
//    public TeacherAssignment assignTeacherToClass(TeacherAssignment assignment) {
//        return repository.save(assignment);
//    }




}
