package assignment;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class EmployeeService {
    private final List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public Map<String, List<Employee>> getEmployeesByDepartment() {
        return employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));
    }

    public Employee getTopPaidEmployee() {
        return employees.stream().max(Comparator.comparingDouble(Employee::getSalary)).orElse(null);
    }

    public List<Employee> getEmployeesSortedByName() {
        List<Employee> sortedList = new ArrayList<>(employees);
        Collections.sort(sortedList, (e1, e2) -> e1.getName().compareTo(e2.getName()));
        return sortedList;
    }
}