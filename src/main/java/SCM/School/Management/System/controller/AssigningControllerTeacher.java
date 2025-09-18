package SCM.School.Management.System.controller;

import SCM.School.Management.System.DTO.ClassWiseCourseDto;
import SCM.School.Management.System.DTO.ClassWiseSectionDTO;
import SCM.School.Management.System.model.*;
import SCM.School.Management.System.service.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/teacher")
public class AssigningControllerTeacher {

    private final TeacherService teacherService;
    private final ClassWiseSectionService classWiseSectionService;
    private final TeacherAssignmentService teacherAssignmentService;
    private final CourseService courseService;
    private final ClassWiseCourseService classWiseCourseService;

    public AssigningControllerTeacher(
            TeacherService teacherService,
            ClassWiseSectionService classWiseSectionService,
            TeacherAssignmentService teacherAssignmentService,
            CourseService courseService, ClassWiseCourseService classWiseCourseService) {
        this.teacherService = teacherService;
        this.classWiseSectionService = classWiseSectionService;
        this.teacherAssignmentService = teacherAssignmentService;
        this.courseService = courseService;
        this.classWiseCourseService = classWiseCourseService;
    }

    @GetMapping("/assign")
    public String showAssignmentForm(Model model) {



        List<Classes> classList = classWiseSectionService.getAllClasses();

        List<ClassWiseSections> classWiseSectionList = classWiseSectionService.getAllClassWiseSections();
        List<Teacher> teacherList = teacherService.getAllTeachers();
        List<Courses> coursesList = classWiseCourseService.getAllCourses();

//        List<String> specificClassName = classSectionService.getAllClasses().stream().map(Classes::getClassName).distinct().toList();

        model.addAttribute("classList", classList);
        model.addAttribute("classWiseSectionList", classWiseSectionList);
        model.addAttribute("teacherList", teacherList);
        model.addAttribute("coursesList", coursesList);
        model.addAttribute("assignment", new TeacherAssignment());
        return "teacher/assignment";
    }



    @GetMapping("/findSectionByClassName/{className}")
    public ResponseEntity<List<ClassWiseSectionDTO>> getClassWiseSectionByClassName(@PathVariable String className) {




        // Get the sections
        List<ClassWiseSectionDTO> sections = classWiseSectionService.getAllClassWiseSectionByClassName(className);

        System.out.println("Request received for class name: " + className);

        // Log what we found
        System.out.println("Found " + sections.size() + " sections for class " + className);
        for (ClassWiseSectionDTO section : sections) {
            System.out.println("Section: " + section.toString());
        }

        return ResponseEntity.ok(sections);
    }

    @GetMapping("/findCourseByClassName/{className}")
    public ResponseEntity<List<ClassWiseCourseDto>> getClassWiseCourseByClassName(@PathVariable String className) {




        // Get the sections
        List<ClassWiseCourseDto> courses = classWiseCourseService.getAllClassWiseCourseByClassName(className);

        System.out.println("Request received for class name: " + className);

        // Log what we found
        System.out.println("Found " + courses.size() + " Courses for class " + className);
        for (ClassWiseCourseDto courseDto : courses) {
            System.out.println("Section: " + courseDto.toString());
        }

        return ResponseEntity.ok(courses);
    }

    @PostMapping("/assignment")
    public String assignTeacherToClass(
            @RequestParam Long teacherId,
            @RequestParam Long classId,
            @RequestParam Long sectionId,
            @RequestParam Long courseId,
            @ModelAttribute TeacherAssignment assignment) {

        Teacher teacher = teacherService.getTeacherById(teacherId);
        ClassWiseSections classWiseSection = classWiseSectionService.getClassWiseSectionByClassAndSection(classId, sectionId);
        ClassWiseCourse classWiseCourse = classWiseCourseService.getClassWiseSectionByClassAndSection(classId, courseId);

        assignment.setTeacher(teacher);
        assignment.setClassWiseSections(classWiseSection);
        assignment.setClassWiseCourse(classWiseCourse);

        teacherAssignmentService.assignTeacherToClass(assignment);

        return "redirect:/teacher/view";
    }


    @GetMapping("/view")
    public String listAssignments(Model model) {
        model.addAttribute("assignments", teacherAssignmentService.getAllAssignments());
        return "teacher/assignedTeacher";
    }


}
