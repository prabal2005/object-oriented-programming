class Student {
    // Static variable shared across all students
    static String universityName = "National University";
    static int totalStudents = 0;

    // Final variable for roll number (cannot be changed)
    final int rollNumber;

    // Instance variables
    String name;
    String grade;

    // Constructor using 'this'
    public Student(int rollNumber, String name, String grade) {
        this.rollNumber = rollNumber; // final variable assigned here
        this.name = name;
        this.grade = grade;
        totalStudents++; // Increment count whenever a student is created
    }

    // Static method to display total students
    static void displayTotalStudents() {
        System.out.println("Total Students Enrolled: " + totalStudents);
    }

    // Method to display student details
    void displayDetails() {
        System.out.println("University: " + universityName);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
    }

    // Method to update grade
    void updateGrade(String newGrade) {
        this.grade = newGrade;
        System.out.println(name + "'s grade updated to " + grade);
    }
}

public class UniversityStudentManagement {
    public static void main(String[] args) {
        // Creating Student objects
        Student s1 = new Student(101, "Ravi", "A");
        Student s2 = new Student(102, "Priya", "B");

        // Using instanceof before displaying details
        if (s1 instanceof Student) {
            System.out.println("\nStudent 1 Details:");
            s1.displayDetails();
        }

        if (s2 instanceof Student) {
            System.out.println("\nStudent 2 Details:");
            s2.displayDetails();
        }

        // Updating a student's grade with instanceof check
        if (s2 instanceof Student) {
            s2.updateGrade("A+");
        }

        // Display total students
        Student.displayTotalStudents();
    }
}
