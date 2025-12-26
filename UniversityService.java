import java.util.ArrayList;
import java.util.List;

public class UniversityService {
    private List<Course> courses;

    public UniversityService(List<Course> courses) {
        this.courses = courses;
    }

    // Поиск студентов по курсу
    public List<Student> findStudentsByCourse(String courseName) {
        for (Course course : courses) {
            if (course.getName().equalsIgnoreCase(courseName)) {
                return course.getStudents();
            }
        }
        return new ArrayList<>();
    }

    // Фильтрация курсов по числу студентов
    public List<Course> filterCoursesByStudentsCount(int minCount) {
        List<Course> result = new ArrayList<>();
        for (Course course : courses) {
            if (course.getStudentsCount() >= minCount) {
                result.add(course);
            }
        }
        return result;
    }
}
