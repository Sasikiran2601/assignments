package assignment;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
public class MainApp1 {
    public static void main(String[] args) {
        // This is the critical line. It must match the package where your beans are.
        ApplicationContext context = new AnnotationConfigApplicationContext("assignment");
        EmployeeService employeeService = context.getBean(EmployeeService.class);
            employeeService.addEmployee(new Employee(1, "Jane", 75000, "HR"));
            employeeService.addEmployee(new Employee(2, "Mike", 90000, "IT"));
            employeeService.addEmployee(new Employee(3, "Bob", 60000, "HR"));
            employeeService.addEmployee(new Employee(4, "Alice", 110000, "IT"));
            employeeService.addEmployee(new Employee(5, "Peter", 85000, "Finance"));
            System.out.println("Employees grouped by department");
            System.out.println(employeeService.getEmployeesByDepartment());
            System.out.println("\nTop paid employee");
            System.out.println(employeeService.getTopPaidEmployee());
            System.out.println("\n Employees sorted by name (using lambda) ");
            employeeService.getEmployeesSortedByName().forEach(System.out::println);
        }
    }