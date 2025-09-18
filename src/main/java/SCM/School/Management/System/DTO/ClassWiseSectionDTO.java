package SCM.School.Management.System.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClassWiseSectionDTO {
    private Long classId;
    private Long sectionId;
    private String className;
    private String sectionName;

    @Override
    public String toString() {
        return "ClassWiseSectionDTO{" +
                "classId=" + classId +
                ", sectionId=" + sectionId +
                ", className='" + className + '\'' +
                ", sectionName='" + sectionName + '\'' +
                '}';
    }
}
