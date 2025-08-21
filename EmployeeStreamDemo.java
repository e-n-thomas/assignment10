import java.util.*;
import java.util.stream.*;

public class EmployeeStreamDemo {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Aditya", "IT", 60000),
            new Employee(2, "Aditya2", "Finance", 45000),
            new Employee(3, "Aditya3", "IT", 70000),
            new Employee(4, "Aditya4", "HR", 40000),
            new Employee(5, "Aditya5", "Finance", 80000)
        );

        List<Employee> highEarners = employees.stream()
                .filter(e -> e.getSalary() > 50000)
                .collect(Collectors.toList());
        System.out.println("Employees with salary > 50000 → " +
                highEarners.stream().map(Employee::getName).collect(Collectors.joining(", ")));

        List<String> upperNames = employees.stream()
                .map(e -> e.getName().toUpperCase())
                .collect(Collectors.toList());
        System.out.println("Names in uppercase → " + upperNames);

        Map<String, List<Employee>> groupedByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println("Grouped by department → " + groupedByDept);

        List<Employee> sortedBySalary = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .collect(Collectors.toList());
        System.out.println("Sorted by salary → " +
                sortedBySalary.stream().map(Employee::getName).collect(Collectors.joining(", ")));

        double avgSalary = employees.stream()
                .collect(Collectors.averagingDouble(Employee::getSalary));
        System.out.println("Average salary → " + avgSalary);

        Optional<Employee> firstEmployee = employees.stream().findFirst();
        firstEmployee.ifPresent(e -> System.out.println("First employee (Optional) → " + e.getName()));

        BonusCalculator bonusCalculator = s -> s * 1.10; // 10% bonus
        employees.forEach(e -> {
            double newSalary = bonusCalculator.calculate(e.getSalary());
            e.setSalary(newSalary);
            System.out.println("Bonus salary for " + e.getName() + " → " + newSalary);
        });
    }
}
