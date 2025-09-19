package assignment;

import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Service
public class StudentService {
    public void printStudentRankings(List<Student> students) {
        System.out.println("--- Students sorted by ID ---");
        Collections.sort(students, Comparator.comparingInt(Student::getId));
        students.forEach(System.out::println);

        System.out.println("\n--- Students ranked by marks (desc), then by ID (asc) ---");
        Collections.sort(students, Comparator.comparingInt(Student::getMarks).reversed()
                .thenComparingInt(Student::getId));
        students.forEach(System.out::println);
    }
}
