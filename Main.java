import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Создание курсов
        Course math = new Course("Математика");
        Course programming = new Course("Программирование");

        // Создание студентов
        Student s1 = new Student(1, "Иванов Иван Иванович", "Математика");
        Student s2 = new Student(2, "Петров Пётр Петрович", "Программирование");
        Student s3 = new Student(3, "Сидорова Анна Сергеевна", "Программирование");

        // Добавление студентов на курсы
        math.addStudent(s1);
        programming.addStudent(s2);
        programming.addStudent(s3);

        // Создание преподавателя
        Teacher teacher = new Teacher("Смирнов Алексей Викторович");
        teacher.addCourse(math);
        teacher.addCourse(programming);

        // Список курсов
        List<Course> courses = new ArrayList<>();
        courses.add(math);
        courses.add(programming);

        // Сервис
        UniversityService service = new UniversityService(courses);

        // Поиск студентов по курсу
        System.out.println("Студенты курса 'Программирование':");
        for (Student s : service.findStudentsByCourse("Программирование")) {
            System.out.println(s);
        }

        // Фильтрация курсов по числу студентов
        System.out.println("\nКурсы с количеством студентов >= 2:");
        for (Course c : service.filterCoursesByStudentsCount(2)) {
            System.out.println(c);
        }
    }
}
