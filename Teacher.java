import java.util.ArrayList;
import java.util.List;

public class Teacher {
    private String fullName;
    private List<Course> courses;

    public Teacher(String fullName) {
        this.fullName = fullName;
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Course> getCourses() {
        return courses;
    }

    @Override
    public String toString() {
        return "Teacher{fullName='" + fullName + "', coursesCount=" + courses.size() + "}";
    }
}
