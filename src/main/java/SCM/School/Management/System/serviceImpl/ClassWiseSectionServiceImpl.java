package SCM.School.Management.System.serviceImpl;

import SCM.School.Management.System.DTO.ClassWiseSectionDTO;
import SCM.School.Management.System.model.ClassWiseSections;
import SCM.School.Management.System.model.Classes;
import SCM.School.Management.System.model.Sections;
import SCM.School.Management.System.repository.ClassWiseSectionRepository;
import SCM.School.Management.System.repository.ClassesRepository;
import SCM.School.Management.System.repository.SectionsRepository;
import SCM.School.Management.System.service.ClassWiseSectionService;
import org.springframework.stereotype.Service;
import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.Optional;

@Service
public class ClassWiseSectionServiceImpl implements ClassWiseSectionService {

    private final ClassWiseSectionRepository classWiseSectionRepository;
    private final ClassesRepository classesRepository;
    private final SectionsRepository sectionsRepository;


    public ClassWiseSectionServiceImpl(ClassWiseSectionRepository classWiseSectionRepository, ClassesRepository classesRepository, SectionsRepository sectionsRepository) {
        this.classWiseSectionRepository = classWiseSectionRepository;
        this.classesRepository = classesRepository;
        this.sectionsRepository = sectionsRepository;

    }

    @Override
    public List<Classes> getAllClasses() {
        return classesRepository.findAll();
    }

    @Override
    public List<Sections> getAllSections() {
        return sectionsRepository.findAll();
    }

    @Override
    public List<ClassWiseSections> getAllClassWiseSections() {
        return classWiseSectionRepository.findAll();
    }

    @Override
    public void saveClass(Classes classes) {

        if (classes != null){
            classesRepository.save(classes);
        }

    }

    @Override
    public void saveSections(Sections sections) {
        if (sections != null){
            sectionsRepository.save(sections);
        }
    }

    @Override
    public void saveClassWiseSections(Long classId, Long sectionId) {
        Optional<Classes> classes = classesRepository.findById(classId);
        Optional<Sections> sections = sectionsRepository.findById(sectionId);

        if (classes.isPresent() && sections.isPresent()){
            ClassWiseSections classWiseSections = new ClassWiseSections();
            classWiseSections.setClasses(classes.get());
            classWiseSections.setSections(sections.get());
            classWiseSectionRepository.save(classWiseSections);
        }else {
            throw new IllegalArgumentException("Invalid Class or Section ID");
        }

    }

    @Override
    public List<ClassWiseSectionDTO> getAllClassWiseSectionByClassName(String className) {



       List<ClassWiseSections>  classWiseSections = classWiseSectionRepository.findClassesWiseSectionsByClassName(className);

        System.out.println("Service: found " + classWiseSections.size() + " classWiseSections records");

        System.out.println(classWiseSections.isEmpty());

        System.out.println("Service: getting sections for class name: " + className);

        List<ClassWiseSectionDTO> classWiseSectionDTOS = classWiseSections
                .stream()
                .map(classWiseSection ->{
                    ClassWiseSectionDTO classWiseSectionDTO = new ClassWiseSectionDTO();
                    classWiseSectionDTO.setClassId(classWiseSection.getClasses().getId());
                    classWiseSectionDTO.setClassName(classWiseSection.getClasses().getClassName());
                    classWiseSectionDTO.setSectionId(classWiseSection.getSections().getSectionId());
                    classWiseSectionDTO.setSectionName(classWiseSection.getSections().getSectionName());

                    System.out.println("Crated Dto: "+ classWiseSectionDTO);

                    return classWiseSectionDTO;
                })
                .toList();

        return classWiseSectionDTOS ;
    }

    @Override
    public void deleteClassSectionById(Long id) {
        ClassWiseSections classWiseSections = classWiseSectionRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Invalid Class Id"));
        classWiseSectionRepository.delete(classWiseSections);
    }

    @Override
    public ClassWiseSections getClassWiseSection(Long id) {
        return classWiseSectionRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Invalid Class Id"));
    }

    @Override
    public void updateClassWiseSection(Long id, String className, String sectionName) {
        ClassWiseSections optionalClassWiseSection = classWiseSectionRepository.findById(id).get();
        Classes classes = optionalClassWiseSection.getClasses();
        Sections sections = optionalClassWiseSection.getSections();

        if (!className.isEmpty() && !sectionName.isEmpty()){
            classes.setClassName(className);
            sections.setSectionName(sectionName);

            optionalClassWiseSection.setClasses(classes);
            optionalClassWiseSection.setSections(sections);
        }

        System.out.println("Updated Class-wise Section: "+ optionalClassWiseSection);
        classWiseSectionRepository.save(optionalClassWiseSection);
    }

    @Override
    public void updateClass(Long id, Classes classes) {

        Classes getClassByID = classesRepository.findById(id).get();
        BeanUtils.copyProperties(classes, getClassByID);
        classesRepository.save(getClassByID);
    }

    @Override
    public void deleteClassById(Long id) {
        classesRepository.deleteById(id);
    }

    @Override
    public void updateSection(Long id, Sections sections) {
        Sections getSectionById = sectionsRepository.findById(id).get();
        BeanUtils.copyProperties(sections,getSectionById);
        sectionsRepository.save(getSectionById);
    }

    @Override
    public void deleteSectionById(Long id) {
        sectionsRepository.deleteById(id);
    }

    @Override
    public List<Sections> getSectionsByClassId(Long classId) {

        List<Sections> sectionsList = classWiseSectionRepository.findByClassesId(classId)
                .stream()
                .map(ClassWiseSections::getSections)
                .toList();

        sectionsList.forEach(sections -> System.out.println("Section Name:"+ sections.getSectionName()));

        return sectionsList;  // Ensure repository method exists
    }

    public ClassWiseSections getClassWiseSectionByClassAndSection(Long classId, Long sectionId) {
        return classWiseSectionRepository.findByClassesIdAndSectionsSectionId(classId, sectionId)
                .orElseThrow(() -> new RuntimeException("Class-Section combination not found."));
    }
}
