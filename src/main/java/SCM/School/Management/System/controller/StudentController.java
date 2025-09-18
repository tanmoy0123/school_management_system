package SCM.School.Management.System.controller;

import SCM.School.Management.System.model.Student;
import SCM.School.Management.System.service.ClassWiseSectionService;
import SCM.School.Management.System.service.StudentService;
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
@RequestMapping("/student")
public class StudentController {

//    private static final String UPLOAD_DIRECTORY = "src/main/resources/static/uploads/student/";

//    private static final String UPLOAD_DIRECTORY = "src" + File.separator + "main" + File.separator + "resources" + File.separator + "static" + File.separator + "uploads" + File.separator + "student" + File.separator;

//    @Value("${file.uplod.dir}")
    private final String uploadDir;

    private final StudentService studentService;
    private final ClassWiseSectionService classWiseSectionService;

    public StudentController(StudentService studentService, ClassWiseSectionService classWiseSectionService, @Value("${file.upload.dir}") String uploadDir) {
        this.studentService = studentService;
        this.uploadDir = Paths.get(System.getProperty("user.dir"), "src", "main", "resources", "static", uploadDir).toString();
        this.classWiseSectionService = classWiseSectionService;
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("classes", classWiseSectionService.getAllClasses());
        model.addAttribute("sections", classWiseSectionService.getAllSections());
        return "student/form";
    }

    @PostMapping("/save")
    public String saveStudent(
            @ModelAttribute Student student,
            @RequestParam("photo") MultipartFile photo,
            @RequestParam("documentType") String documentType, // New parameter for document type
            @RequestParam("document") MultipartFile document,
            Model model) {

        try {
            // Ensure upload directory exists
            Files.createDirectories(Paths.get(uploadDir));

//            File uploadDir = new File(UPLOAD_DIRECTORY);
//            if (!uploadDir.exists()) {
//                uploadDir.mkdirs();
//            }

            // Save photo
            if (!photo.isEmpty()) {
                String photoName = student.getName().replaceAll(" ", "_") + "_photo_" + UUID.randomUUID() + "." + getFileExtension(photo.getOriginalFilename());
                Path photoPath = Paths.get(photoName);
                System.out.println("Saving photo to: " + photoPath);  // Log path
                Files.write(photoPath, photo.getBytes());
                student.setPhotoUrl("/uploads/student/" + photoName);
            }

// Save document
            if (!document.isEmpty()) {
                String documentName = student.getName().replaceAll(" ", "_") + "_" + documentType.toLowerCase() + "_" + UUID.randomUUID() + "." + getFileExtension(document.getOriginalFilename());
                Path documentPath = Paths.get( documentName);
                System.out.println("Saving document to: " + documentPath);  // Log path
                Files.write(documentPath, document.getBytes());
                student.setDocumentsUrl("/uploads/student/" + documentName);
            }

            studentService.saveStudent(student);
        } catch (IOException e) {
            e.printStackTrace();
            model.addAttribute("error", "File upload failed!");
            return "student/form";
        }

        return "redirect:/student/list";
    }

    private String getFileExtension(String fileName) {
        return fileName.substring(fileName.lastIndexOf(".") + 1);
    }

    @GetMapping("/list")
    public String getAllStudents(Model model) {
        List<Student> stuList = studentService.getAllStudents();
        model.addAttribute("studList", stuList);
        return "student/list";
    }


}

