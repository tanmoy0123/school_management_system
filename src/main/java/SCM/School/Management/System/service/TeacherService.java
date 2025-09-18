package SCM.School.Management.System.service;

import SCM.School.Management.System.model.Teacher;
import SCM.School.Management.System.model.TeacherAssignment;

import java.util.List;

public interface TeacherService {

    List<Teacher> getAllTeachers();

    Teacher getTeacherById(Long id);

    Teacher saveTeacher(Teacher teacher);

    void deleteTeacher(Long id);

    Teacher editTeacher(Teacher teacher,Long teacherId);

//    public List<TeacherAssignment> getAllAssignments();
//    public TeacherAssignment assignTeacherToClass(TeacherAssignment assignment);
}
