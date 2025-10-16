import java.util.*;
class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;
    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }
    public void setName(String name) { this.name = name; }
    public void setDepartment(String department) { this.department = department; }
    public void setSalary(double salary) { this.salary = salary; }
    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Department: %s | Salary: %.2f", id, name, department, salary);
    }
}
public class EmployeeManagementSystem {
    private Map<Integer, Employee> employees = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);
    public void start() {
        while (true) {
            System.out.println("\nEmployee Management System");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. List All Employees");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewEmployee();
                case 3 -> updateEmployee();
                case 4 -> deleteEmployee();
                case 5 -> listEmployees();
                case 6 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
    private void addEmployee() {
        System.out.print("Enter employee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (employees.containsKey(id)) {
            System.out.println("Employee with this ID already exists.");
            return;
        }
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter department: ");
        String department = scanner.nextLine();
        System.out.print("Enter salary: ");
        double salary = scanner.nextDouble();
        scanner.nextLine();
        Employee employee = new Employee(id, name, department, salary);
        employees.put(id, employee);
        System.out.println("Employee added successfully.");
    }
    private void viewEmployee() {
        System.out.print("Enter employee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        Employee emp = employees.get(id);
        if (emp == null) {
            System.out.println("Employee not found.");
        } else {
            System.out.println(emp);
        }
    }
    private void updateEmployee() {
        System.out.print("Enter employee ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Employee emp = employees.get(id);
        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }
        System.out.print("Enter new name (leave blank to keep unchanged): ");
        String name = scanner.nextLine();
        if (!name.isEmpty()) emp.setName(name);

        System.out.print("Enter new department (leave blank to keep unchanged): ");
        String dept = scanner.nextLine();
        if (!dept.isEmpty()) emp.setDepartment(dept);
        System.out.print("Enter new salary (or -1 to keep unchanged): ");
        double salary = scanner.nextDouble();
        scanner.nextLine();
        if (salary >= 0) emp.setSalary(salary);

        System.out.println("Employee updated successfully.");
    }
    private void deleteEmployee() {
        System.out.print("Enter employee ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (employees.remove(id) != null) {
            System.out.println("Employee deleted.");
        } else {
            System.out.println("Employee not found.");
        }
    }
    private void listEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        System.out.println("All Employees:");
        employees.values().forEach(System.out::println);
    }
    public static void main(String[] args) {
        new EmployeeManagementSystem().start();
    }
}
