package SCM.School.Management.System.controller;

import SCM.School.Management.System.model.ClassWiseSections;
import SCM.School.Management.System.model.Teacher;
import SCM.School.Management.System.model.TeacherAssignment;
import SCM.School.Management.System.service.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;


@Controller
@RequestMapping("/teacher")
public class TeacherController {


    private final String uploadDir;
    private final TeacherService teacherService;
    private final CourseService courseService;

    public TeacherController(@Value("${file.upload.dir}") String uploadDir, TeacherService teacherService, CourseService courseService) {
        this.uploadDir = Paths.get(System.getProperty("user.dir"), "src", "main", "resources", "static", uploadDir).toString();
        this.teacherService = teacherService;
        this.courseService = courseService;
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("teacher", new Teacher());
        return "teacher/enrollment";  // Pointing to your HTML form
    }

    @PostMapping("/save")
    public String saveTeacher(
            @ModelAttribute Teacher teacher,
            @RequestParam("photo") MultipartFile photo,
            @RequestParam("documentType") String documentType,
            @RequestParam("document") MultipartFile document,
            Model model) {

        try {
            // Ensure upload directory exists
            Files.createDirectories(Paths.get(uploadDir));

            // Save photo
            if (!photo.isEmpty()) {
                String photoName = teacher.getName().replaceAll(" ", "_") + "_photo_" + UUID.randomUUID() + "." + getFileExtension(photo.getOriginalFilename());
                Path photoPath = Paths.get(uploadDir, photoName);
                System.out.println("Saving photo to: " + photoPath);  // Log path
                Files.write(photoPath, photo.getBytes());
                teacher.setPhotoUrl("/uploads/student/" + photoName);
            }

            // Save document
            if (!document.isEmpty()) {
                String documentName = teacher.getName().replaceAll(" ", "_") + "_" + documentType.toLowerCase() + "_" + UUID.randomUUID() + "." + getFileExtension(document.getOriginalFilename());
                Path documentPath = Paths.get(uploadDir, documentName);
                System.out.println("Saving document to: " + documentPath);  // Log path
                Files.write(documentPath, document.getBytes());
                teacher.setDocumentsUrl("/uploads/student/" + documentName);
            }

            teacherService.saveTeacher(teacher);
        } catch (IOException e) {
            e.printStackTrace();
            model.addAttribute("error", "File upload failed!");
            return "teacher/enrollment";
        }
        teacherService.saveTeacher(teacher);


        return "redirect:/teacher/list"; // Redirect to the teacher list after saving
    }

    @GetMapping("/list")
    public String listTeachers(Model model){
        List<Teacher> teachers = teacherService.getAllTeachers();
        model.addAttribute("teachers",teachers);
        return "teacher/list";
    }

    @GetMapping("/edit/{teacherId}")
    public String showUpdateForm (Model model ,@PathVariable Long teacherId){
        Teacher teacher = teacherService.getTeacherById(teacherId);
        model.addAttribute("teacher",teacher);
        return "teacher/editTeacher";
    }

//    @PostMapping("/update/{teacherId}")
//    public String editTeacher(@ModelAttribute Teacher teacher , @PathVariable Long teacherId){
//        teacher.setId(teacherId);
//        teacherService.saveTeacher(teacher);
//        return "redirect:/teacher/list";
//    }

    @PostMapping("/update/{teacherId}")
    public String editTeacher(@ModelAttribute Teacher teacher , @PathVariable Long teacherId){
       // teacher.setId(teacherId);
        teacherService.editTeacher(teacher,teacherId);
        return "redirect:/teacher/list";
    }


    @GetMapping("/delete/{teacherId}")
    public String afterDeletingTeacherList (@PathVariable Long teacherId){
        teacherService.deleteTeacher(teacherId);
        return "redirect:/teacher/list";
    }

    private String getFileExtension(String fileName) {
        return fileName.substring(fileName.lastIndexOf(".") + 1);
    }






}
