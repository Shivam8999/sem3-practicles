// Slip 9: Simple HR Application using Spring Framework
import java.util.ArrayList;
import java.util.List;

/**
 * Model class: Employee Bean
 */
class Employee {
    private int id;
    private String name;
    private String department;
    private String designation;
    private double salary;

    public Employee() {}

    public Employee(int id, String name, String department, String designation, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public String toString() {
        return String.format("Employee [ID=%d, Name=%s, Dept=%s, Role=%s, Salary=%.2f]",
                id, name, department, designation, salary);
    }
}

/**
 * Service Layer: HRService / HRDepartment managing employees
 * Demonstrates Spring Dependency Injection (IoC)
 */
class HRService {
    private String companyName;
    private List<Employee> employeeList;

    public HRService() {
        this.employeeList = new ArrayList<>();
    }

    public HRService(String companyName) {
        this.companyName = companyName;
        this.employeeList = new ArrayList<>();
    }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public List<Employee> getEmployeeList() { return employeeList; }
    public void setEmployeeList(List<Employee> employeeList) { this.employeeList = employeeList; }

    public void addEmployee(Employee emp) {
        employeeList.add(emp);
        System.out.println("Added Employee: " + emp.getName());
    }

    public void displayAllEmployees() {
        System.out.println("=== " + (companyName != null ? companyName : "Company") + " HR Employee Directory ===");
        for (Employee emp : employeeList) {
            System.out.println(emp);
        }
    }

    public double calculateTotalPayroll() {
        double total = 0;
        for (Employee emp : employeeList) {
            total += emp.getSalary();
        }
        return total;
    }
}

/**
 * Demonstration of Spring Framework Inversion of Control (IoC) & Dependency Injection (DI)
 * Contains both Spring-ready structure and standalone runner for direct execution.
 */
public class HRApplication {
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("      Spring Framework HR Application Demo       ");
        System.out.println("=================================================");

        // In a Spring container, these beans are wired via applicationContext.xml:
        // <bean id="emp1" class="Employee"> ... </bean>
        // <bean id="hrService" class="HRService"> ... </bean>
        
        HRService hrService = new HRService("TechCorp Solutions Pvt Ltd");

        Employee emp1 = new Employee(101, "Alice Smith", "Engineering", "Software Architect", 95000);
        Employee emp2 = new Employee(102, "Bob Jones", "HR", "HR Manager", 75000);
        Employee emp3 = new Employee(103, "Charlie Brown", "Finance", "Senior Accountant", 68000);

        hrService.addEmployee(emp1);
        hrService.addEmployee(emp2);
        hrService.addEmployee(emp3);

        System.out.println();
        hrService.displayAllEmployees();

        System.out.println();
        System.out.println("Total Monthly Payroll: $" + hrService.calculateTotalPayroll());
        System.out.println("=================================================");
    }
}
