package assignment;// Application.java

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(Application.class, args);
        StudentService studentService = context.getBean(StudentService.class);

        List<Student> students = new ArrayList<>();
        students.add(new Student(101, "Alice", 95));
        students.add(new Student(102, "Bob", 88));
        students.add(new Student(103, "Charlie", 95));
        students.add(new Student(104, "David", 90));
        students.add(new Student(105, "Eve", 90));

        studentService.printStudentRankings(students);
    }
}