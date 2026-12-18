import java.util.*;
class Employee {
    String name;
    String dept;
    int salary;
    Employee(String name, String dept, int salary) {
        this.name = name;
        this.dept = dept;
        this.salary = salary;
    }
    public String toString() {
        return name + " | " + dept + " | ₹" + salary;
    }
}
public class Main {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Rahul", "IT", 60000));
        employees.add(new Employee("Priya", "HR", 45000));
        employees.add(new Employee("Arun", "IT", 80000));
        employees.add(new Employee("Sneha", "HR", 65000));
        employees.add(new Employee("Kavin", "Finance", 70000));
        employees.add(new Employee("Divya", "IT", 75000));
        employees.add(new Employee("Vikram", "Finance", 55000));
        employees.add(new Employee("Meena", "HR", 80000));
        employees.sort(
            Comparator.comparing(e -> e.name)
        );
        System.out.println("===== SORTED BY NAME =====");

        for (Employee e : employees) {
            System.out.println(e);
        }
        employees.sort(
            Comparator.comparing((Employee e) -> e.dept)
            .thenComparing(
                Comparator.comparingInt(
                    (Employee e) -> e.salary
                ).reversed()
            )
        );
        System.out.println("\n===== SORTED BY DEPARTMENT AND SALARY =====");

        for (Employee e : employees) {
            System.out.println(e);
        }

        HashMap<String, ArrayList<Employee>> groups =
            new HashMap<>();

        for (Employee e : employees) {

            groups.putIfAbsent(e.dept, new ArrayList<>());

            groups.get(e.dept).add(e);
        }

        System.out.println("\n===== HIGHEST PAID EMPLOYEE IN EACH DEPARTMENT =====");

        for (String dept : groups.keySet()) {

            ArrayList<Employee> list = groups.get(dept);

            Employee highest = list.get(0);

            for (Employee e : list) {

                if (e.salary > highest.salary) {
                    highest = e;
                }
            }

            System.out.println(dept + " : " + highest);
        }
    }
}
