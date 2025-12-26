public class Student {
    private int id;
    private String fullName;
    private String course;

    public Student(int id, String fullName, String course) {
        this.id = id;
        this.fullName = fullName;
        this.course = course;
    }

    public String getCourse() {
        return course;
    }

    public String getFullName() {
        return fullName;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", fullName='" + fullName + "', course='" + course + "'}";
    }
}
