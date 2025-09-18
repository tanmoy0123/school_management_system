package SCM.School.Management.System.serviceImpl;

import SCM.School.Management.System.model.Sections;
import SCM.School.Management.System.model.TeacherAssignment;
import SCM.School.Management.System.repository.SectionsRepository;
import SCM.School.Management.System.repository.TeacherAssignmentRepository;
import SCM.School.Management.System.service.TeacherAssignmentService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherAssignmentServiceImpl implements TeacherAssignmentService {

    private final TeacherAssignmentRepository repository;

    public TeacherAssignmentServiceImpl(TeacherAssignmentRepository repository, SectionsRepository sectionsRepository) {
        this.repository = repository;
    }

    @Override
    public List<TeacherAssignment> getAllAssignments() {
        return repository.findAll();
    }

    @Transactional
    @Override
    public TeacherAssignment assignTeacherToClass(TeacherAssignment assignment) {

        return repository.save(assignment);
    }



}