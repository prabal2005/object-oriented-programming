class Vehicle {
    // Static variable shared across all vehicles
    static double registrationFee = 5000.0; // in currency units

    // Final variable for unique registration number
    final String registrationNumber;

    // Instance variables
    String ownerName;
    String vehicleType;

    // Constructor using 'this'
    public Vehicle(String ownerName, String vehicleType, String registrationNumber) {
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.registrationNumber = registrationNumber; // final variable assigned
    }

    // Static method to update registration fee
    static void updateRegistrationFee(double newFee) {
        registrationFee = newFee;
        System.out.println("Registration fee updated to: " + registrationFee);
    }

    // Method to display vehicle details
    void displayDetails() {
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Registration Fee: " + registrationFee);
    }
}

public class VehicleRegistrationSystem {
    public static void main(String[] args) {
        // Creating Vehicle objects
        Vehicle v1 = new Vehicle("Arjun", "Car", "MH12AB1234");
        Vehicle v2 = new Vehicle("Sita", "Bike", "MH14XY5678");

        // Using instanceof before displaying details
        if (v1 instanceof Vehicle) {
            System.out.println("\nVehicle 1 Details:");
            v1.displayDetails();
        }

        if (v2 instanceof Vehicle) {
            System.out.println("\nVehicle 2 Details:");
            v2.displayDetails();
        }

        // Update registration fee
        Vehicle.updateRegistrationFee(5500.0);

        // Display updated fee
        System.out.println("\nAfter updating registration fee:");
        v1.displayDetails();
        v2.displayDetails();
    }
}
