class Patient {
    // Static variable shared among all patients
    static String hospitalName = "City Care Hospital";
    static int totalPatients = 0;

    // Final variable for unique patient ID
    final int patientID;

    // Instance variables
    String name;
    int age;
    String ailment;

    // Constructor using 'this'
    public Patient(int patientID, String name, int age, String ailment) {
        this.patientID = patientID; // final variable assigned here
        this.name = name;
        this.age = age;
        this.ailment = ailment;
        totalPatients++; // increment count whenever a new patient is admitted
    }

    // Static method to get total patients
    static void getTotalPatients() {
        System.out.println("Total Patients Admitted: " + totalPatients);
    }

    // Method to display patient details
    void displayDetails() {
        System.out.println("Hospital Name: " + hospitalName);
        System.out.println("Patient ID: " + patientID);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Ailment: " + ailment);
    }
}

public class HospitalManagementSystem {
    public static void main(String[] args) {
        // Creating Patient objects
        Patient p1 = new Patient(101, "Rahul", 45, "Fever");
        Patient p2 = new Patient(102, "Sneha", 32, "Fracture");

        // Using instanceof before displaying details
        if (p1 instanceof Patient) {
            System.out.println("\nPatient 1 Details:");
            p1.displayDetails();
        }

        if (p2 instanceof Patient) {
            System.out.println("\nPatient 2 Details:");
            p2.displayDetails();
        }

        // Display total patients admitted
        Patient.getTotalPatients();
    }
}
