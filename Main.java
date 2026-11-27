import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

// Main class to run the Vehicle Rental Management System
public class Main {

    // Main method where program execution starts
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        RentalManagement rental = new RentalManagement();

        // Creating three sample vehicles and adding them to the system
        rental.addVehicle(new Vehicle("Camry", "Toyota", 2022, true, 60.0));
        rental.addVehicle(new Vehicle("Taurus", "Ford", 2020, false, 50.0));
        rental.addVehicle(new Vehicle("Accord", "Honda", 2021, true, 55.0));

        int roleChoice = 0;

        // Main program loop to select user role
        while (roleChoice != 3) {
            System.out.println("\n--- Welcome to Vehicle Rental System ---");
            System.out.println("Select your role:");
            System.out.println("1. Agent");
            System.out.println("2. Client");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            // Handling invalid non-numeric input in main menu
            try {
                roleChoice = input.nextInt();
                input.nextLine(); // consume newline
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number (1-3).");
                input.nextLine(); // clear invalid inputls
                continue;
            }

            if (roleChoice == 1) {
                // Agent Menu loop with full system access
                int agentChoice = 0;
                while (agentChoice != 6) {
                    System.out.println("\n--- Agent Menu ---");
                    System.out.println("1. Add a new vehicle");
                    System.out.println("2. Display available vehicles");
                    System.out.println("3. Search for a vehicle");
                    System.out.println("4. Rent a vehicle");
                    System.out.println("5. Return a vehicle");
                    System.out.println("6. Back to main menu");
                    System.out.print("Enter your choice: ");

                    // Handling invalid non-numeric input in agent menu
                    try {
                        agentChoice = input.nextInt();
                        input.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Please enter a number (1-6).");
                        input.nextLine();
                        continue;
                    }

                    if (agentChoice == 1) {
                        // Reading and validating new vehicle information from agent
                        try {
                            System.out.print("Name: ");
                            String name = input.nextLine();

                            System.out.print("Brand: ");
                            String brand = input.nextLine();

                            if (name.trim().isEmpty() || brand.trim().isEmpty()) {
                                System.out.println("Error: Vehicle name and brand cannot be empty.");
                                continue;
                            }

                            System.out.print("Year: ");
                            int year = input.nextInt();
                            input.nextLine();
                            if (year < 1900 || year > 2030) {
                                System.out.println("Error: Please enter a valid manufacturing year.");
                                continue;
                            }

                            System.out.print("Insurance included? (yes/no): ");
                            String ins = input.nextLine();
                            boolean insuranceIncluded;
                            if (ins.equalsIgnoreCase("yes")) {
                                insuranceIncluded = true;
                            } else if (ins.equalsIgnoreCase("no")) {
                                insuranceIncluded = false;
                            } else {
                                System.out.println("Error: Please enter 'yes' or 'no' for insurance.");
                                continue;
                            }

                            System.out.print("Daily rate: ");
                            double rate = input.nextDouble();
                            input.nextLine();
                            if (rate <= 0) {
                                System.out.println("Error: Daily rate must be greater than 0.");
                                continue;
                            }
                            
                            Vehicle newVehicle = new Vehicle(name, brand, year, insuranceIncluded, rate);
                            rental.addVehicle(newVehicle);
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input! Year and daily rate must be numbers.");
                            input.nextLine(); // clear buffer
                        }

                    } else if (agentChoice == 2) {
                        rental.displayAvailableVehicles();

                    } else if (agentChoice == 3) {
                        System.out.print("Enter name or brand: ");
                        String keyword = input.nextLine();
                        rental.searchVehicle(keyword);

                    } else if (agentChoice == 4) {
                        System.out.print("Enter vehicle name to rent: ");
                        String rentName = input.nextLine();
                        rental.rentVehicle(rentName);

                    } else if (agentChoice == 5) {
                        System.out.print("Enter vehicle name to return: ");
                        String returnName = input.nextLine();
                        rental.returnVehicle(returnName);

                    } else if (agentChoice == 6) {
                        System.out.println("Returning to main menu...");

                    } else {
                        System.out.println("Invalid choice, try again.");
                    }
                }

            } else if (roleChoice == 2) {
                // Client Menu loop (search and exit only)
                int clientChoice = 0;
                while (clientChoice != 2) {
                    System.out.println("\n--- Client Menu ---");
                    System.out.println("1. Search for a vehicle by name or brand");
                    System.out.println("2. Exit");
                    System.out.print("Enter your choice: ");

                    // Handling invalid non-numeric input in client menu
                    try {
                        clientChoice = input.nextInt();
                        input.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Please enter a number (1 or 2).");
                        input.nextLine();
                        continue;
                    }

                    if (clientChoice == 1) {
                        System.out.print("Enter name or brand: ");
                        String keyword = input.nextLine();
                        rental.searchVehicle(keyword);
                    } else if (clientChoice == 2) {
                        System.out.println("Exiting client menu...");
                    } else {
                        System.out.println("Invalid choice, try again.");
                    }
                }

            } else if (roleChoice == 3) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }
    }
}

// Class to manage the collection of vehicles and rental operations
class RentalManagement {
    private ArrayList<Vehicle> vehicles;

    // Constructor initializes the vehicles ArrayList
    public RentalManagement() {
        vehicles = new ArrayList<Vehicle>();
    }

    // Method to add a new vehicle to the list
    public void addVehicle(Vehicle v) {
        vehicles.add(v);
        System.out.println("Vehicle added successfully.");
    }

    // Method to display all currently available vehicles
    public void displayAvailableVehicles() {
        boolean found = false;
        int count = 1;
        System.out.println("\n--- Available Vehicles ---");
        for (int i = 0; i < vehicles.size(); i++) {
            Vehicle v = vehicles.get(i);
            if (v.getAvailable() == true) {
                System.out.println(count + ". " + v.toString());
                count++;
                found = true;
            }
        }
        if (found == false) {
            System.out.println("No vehicles available right now.");
        }
    }

    // Method to rent a vehicle and update its availability to false
    public void rentVehicle(String name) {
        if (name.trim().isEmpty()) {
            System.out.println("Error: Please enter a vehicle name.");
            return;
        }
        Vehicle v = findVehicle(name);
        if (v == null) {
            System.out.println("Vehicle not found.");
        } else if (v.getAvailable() == false) {
            System.out.println("Sorry, this vehicle is already rented.");
        } else {
            v.setAvailable(false);
            System.out.println("You rented: " + v.getBrand() + " " + v.getName());
        }
    }

    // Method to return a rented vehicle and update its availability to true
    public void returnVehicle(String name) {
        if (name.trim().isEmpty()) {
            System.out.println("Error: Please enter a vehicle name.");
            return;
        }
        Vehicle v = findVehicle(name);
        if (v == null) {
            System.out.println("Vehicle not found.");
        } else if (v.getAvailable() == true) {
            System.out.println("This vehicle was not rented.");
        } else {
            v.setAvailable(true);
            System.out.println("Returned successfully: " + v.getBrand() + " " + v.getName());
        }
    }

    // Method to search for vehicles by name or brand
    public void searchVehicle(String keyword) {
        if (keyword.trim().isEmpty()) {
            System.out.println("Error: Please enter a name or brand to search.");
            return;
        }
        boolean found = false;
        String key = keyword.toLowerCase();
        for (int i = 0; i < vehicles.size(); i++) {
            Vehicle v = vehicles.get(i);
            if (v.getName().toLowerCase().contains(key) || v.getBrand().toLowerCase().contains(key)) {
                System.out.println(v.toString());
                found = true;
            }
        }
        if (found == false) {
            System.out.println("No matching vehicles found.");
        }
    }

    // Helper method to find a vehicle object by exact name
    private Vehicle findVehicle(String name) {
        for (int i = 0; i < vehicles.size(); i++) {
            Vehicle v = vehicles.get(i);
            if (v.getName().equalsIgnoreCase(name)) {
                return v;
            }
        }
        return null;
    }
}

// Vehicle class meant to mirror real-life vehicles
class Vehicle {
    private String name;
    private String brand;
    private boolean available;
    private int year;
    private boolean insuranceIncluded;
    private double dailyRate;

    // Constructor called whenever we create a new vehicle
    public Vehicle(String name, String brand, int year, boolean insuranceIncluded, double dailyRate) {
        this.name = name;
        this.brand = brand;
        this.year = year;
        this.insuranceIncluded = insuranceIncluded;
        this.dailyRate = dailyRate;
        this.available = true; // Automatically set to true when created
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return this.brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public boolean getAvailable() {
        return this.available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public int getYear() {
        return this.year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean getInsuranceIncluded() {
        return this.insuranceIncluded;
    }

    public void setInsuranceIncluded(boolean insuranceIncluded) {
        this.insuranceIncluded = insuranceIncluded;
    }

    public double getDailyRate() {
        return this.dailyRate;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    @Override
    public String toString() {
        String status;
        if (available == true) {
            status = "Available";
        } else {
            status = "Rented";
        }

        String insurance;
        if (insuranceIncluded == true) {
            insurance = "Yes";
        } else {
            insurance = "No";
        }

        return brand + " " + name + " (" + year + ") - $" + dailyRate + "/day | Insurance: " + insurance + " | Status: " + status;
    }
}