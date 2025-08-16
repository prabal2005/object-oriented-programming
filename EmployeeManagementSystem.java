class Employee {
    // Static variable shared by all employees
    static String companyName = "Tech Innovators Pvt. Ltd.";
    static int totalEmployees = 0;

    // Final variable for employee ID
    final int id;

    // Instance variables
    String name;
    String designation;

    // Constructor using 'this'
    public Employee(String name, int id, String designation) {
        this.name = name;
        this.id = id;  // final variable assigned here
        this.designation = designation;
        totalEmployees++; // Increment count whenever an employee is created
    }

    // Static method to display total employees
    static void displayTotalEmployees() {
        System.out.println("Total Employees: " + totalEmployees);
    }

    // Method to display employee details
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Designation: " + designation);
    }
}

public class EmployeeManagementSystem {
    public static void main(String[] args) {

        // Creating Employee objects
        Employee e1 = new Employee("Alice", 101, "Software Engineer");
        Employee e2 = new Employee("Bob", 102, "Project Manager");

        // Using instanceof before printing details
        if (e1 instanceof Employee) {
            System.out.println("\nEmployee 1 Details:");
            e1.displayDetails();
        }

        if (e2 instanceof Employee) {
            System.out.println("\nEmployee 2 Details:");
            e2.displayDetails();
        }

        // Display total employees
        Employee.displayTotalEmployees();

        // Display company name
        System.out.println("Company Name: " + Employee.companyName);
    }
}
