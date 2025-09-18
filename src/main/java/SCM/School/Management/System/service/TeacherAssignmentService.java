package SCM.School.Management.System.service;

import SCM.School.Management.System.model.Sections;
import SCM.School.Management.System.model.TeacherAssignment;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface TeacherAssignmentService {
    List<TeacherAssignment> getAllAssignments();
    @Transactional
    TeacherAssignment assignTeacherToClass(TeacherAssignment assignment);


}