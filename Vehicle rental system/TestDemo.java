import java.util.Scanner;

public class TestDemo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RentalSystem rentalSystem = new RentalSystem();

        // Adding vehicles to the rental system
        Vehicle car = new Vehicle("Toyota", "Supra", 2020, 100);
        Vehicle motorbike = new Vehicle("Honda", "CXR", 2000, 50);
        Vehicle truck = new Vehicle("Ford", "F150", 2001, 200);

        rentalSystem.addVehicle(car);
        rentalSystem.addVehicle(motorbike);
        rentalSystem.addVehicle(truck);

        while (true) {
            // Menu options for the user
            System.out.println();
            System.out.println("===== Vehicle Rental System =====");
            System.out.println("1. Rent a Vehicle");
            System.out.println("2. Return a Vehicle");
            System.out.println("3. Display Rental Information");
            System.out.println("4. Sort Available Vehicles by Rental Rate");
            System.out.println("5. Exit");
            System.out.println();
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1: {
                    System.out.print("Enter the vehicle make: ");
                    String make = scanner.nextLine();
                    System.out.print("Enter the vehicle model: ");
                    String model = scanner.nextLine();
                
                    Vehicle selectedVehicle = rentalSystem.findAvailableVehicle(make, model);
                
                    if (selectedVehicle != null) {
                        rentalSystem.rentVehicle(selectedVehicle);
                        System.out.print("Enter the rental duration in days: ");
                        int rentalDuration = scanner.nextInt();
                        double rc = rentalSystem.calculateRentalCost(selectedVehicle, rentalDuration);
                        System.out.println("Successfully rented.");
                        System.out.println("Total rental Cost: " + rc);
                    } else {
                        System.out.println("Matching vehicle is not available for rent.");
                    }
                    break;
                }
                

               
                    case 2: {
                        System.out.println("Enter the vehicle make: ");
                        String make = scanner.nextLine();
                        System.out.println("Enter the vehicle model: ");
                        String model = scanner.nextLine();
                    
                        Vehicle selectedVehicle = rentalSystem.findRentedVehicle(make, model);
                    
                        if (selectedVehicle != null) {
                            rentalSystem.returnVehicle(selectedVehicle);
                            System.out.println("Vehicle returned successfully.");
                        } else {
                            System.out.println("Invalid return. Vehicle not rented.");
                        }
                        break;
                    }
                    
              
          
            

                case 3: {
                    rentalSystem.displayRentalInfo();
                    break;
                }

                case 4: {
                    rentalSystem.sortAvailableVehiclesByRentalRate();
                    System.out.println("Available vehicles sorted by rental rate.");
                    break;
                }

                case 5: {
                    System.out.println("Thank you for using the Vehicle Rental System. Goodbye!");
                    scanner.close();
                    System.exit(0);
                }

                default:
                    System.out.println("Invalid choice. Please enter a valid option...");
            }
        }
    }
}
