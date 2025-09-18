package SCM.School.Management.System.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClassWiseCourseDto {
    private Long classId;
    private Long courseId;
    private String className;
    private String courseName;

    @Override
    public String toString() {
        return "ClassWiseCourseDto{" +
                "classId=" + classId +
                ", courseId=" + courseId +
                ", className='" + className + '\'' +
                ", courseName='" + courseName + '\'' +
                '}';
    }
}
