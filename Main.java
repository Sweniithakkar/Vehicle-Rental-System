import java.util.Scanner;

class Vehicle {
    String vehicleId;
    String brand;
    double rentPerHour;
    double rentPerDay;
    boolean isAvailable;

    Vehicle(String vehicleId, String brand, double rentPerHour, double rentPerDay) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.rentPerHour = rentPerHour;
        this.rentPerDay = rentPerDay;
        this.isAvailable = true;
    }
}

class Car extends Vehicle {
    int seats;

    Car(String vehicleId, String brand, double rentPerHour, double rentPerDay, int seats) {
        super(vehicleId, brand, rentPerHour, rentPerDay);
        this.seats = seats;
    }
}

class RentalContract {
    Vehicle vehicle;
    int hours;
    int days;

    RentalContract(Vehicle vehicle, int hours, int days) {
        this.vehicle = vehicle;
        this.hours = hours;
        this.days = days;
    }

    double calculateBill() {
        return (hours * vehicle.rentPerHour) + (days * vehicle.rentPerDay);
    }
}

class VehicleUnavailableException extends Exception {
    VehicleUnavailableException(String msg) {
        super(msg);
    }
}

public class Main {
    public static void main(String[] args) {

        Car car1 = new Car("C1", "Honda", 100, 1000, 5);

        int choice;

        try (Scanner sc = new Scanner(System.in)) {

            do {
                System.out.println("\n--- Vehicle Rental System ---");
                System.out.println("1. Rent Vehicle");
                System.out.println("2. Return Vehicle");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        try {
                            if (!car1.isAvailable) {
                                throw new VehicleUnavailableException("Vehicle not available");
                            }

                            System.out.print("Enter hours: ");
                            int hours = sc.nextInt();

                            System.out.print("Enter days: ");
                            int days = sc.nextInt();

                            if (hours < 0 || days < 0) {
                                System.out.println("Invalid input!");
                                break;
                            }

                            car1.isAvailable = false;

                            RentalContract contract = new RentalContract(car1, hours, days);
                            double bill = contract.calculateBill();

                            System.out.println("Total Bill: " + bill);

                        } catch (VehicleUnavailableException e) {
                            System.out.println(e.getMessage());
                        }
                        break;

                    case 2:
                        car1.isAvailable = true;
                        System.out.println("Vehicle returned successfully!");
                        break;

                    case 3:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 3);
        }
    }
}import java.util.Scanner;

class Vehicle {
    String vehicleId;
    String brand;
    double rentPerHour;
    double rentPerDay;
    boolean isAvailable;

    Vehicle(String vehicleId, String brand, double rentPerHour, double rentPerDay) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.rentPerHour = rentPerHour;
        this.rentPerDay = rentPerDay;
        this.isAvailable = true;
    }
}

class Car extends Vehicle {
    int seats;

    Car(String vehicleId, String brand, double rentPerHour, double rentPerDay, int seats) {
        super(vehicleId, brand, rentPerHour, rentPerDay);
        this.seats = seats;
    }
}

class RentalContract {
    Vehicle vehicle;
    int hours;
    int days;

    RentalContract(Vehicle vehicle, int hours, int days) {
        this.vehicle = vehicle;
        this.hours = hours;
        this.days = days;
    }

    double calculateBill() {
        return (hours * vehicle.rentPerHour) + (days * vehicle.rentPerDay);
    }
}

class VehicleUnavailableException extends Exception {
    VehicleUnavailableException(String msg) {
        super(msg);
    }
}

public class Main {
    public static void main(String[] args) {

        Car car1 = new Car("C1", "Honda", 100, 1000, 5);

        int choice;

        try (Scanner sc = new Scanner(System.in)) {

            do {
                System.out.println("\n--- Vehicle Rental System ---");
                System.out.println("1. Rent Vehicle");
                System.out.println("2. Return Vehicle");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        try {
                            if (!car1.isAvailable) {
                                throw new VehicleUnavailableException("Vehicle not available");
                            }

                            System.out.print("Enter hours: ");
                            int hours = sc.nextInt();

                            System.out.print("Enter days: ");
                            int days = sc.nextInt();

                            if (hours < 0 || days < 0) {
                                System.out.println("Invalid input!");
                                break;
                            }

                            car1.isAvailable = false;

                            RentalContract contract = new RentalContract(car1, hours, days);
                            double bill = contract.calculateBill();

                            System.out.println("Total Bill: " + bill);

                        } catch (VehicleUnavailableException e) {
                            System.out.println(e.getMessage());
                        }
                        break;

                    case 2:
                        car1.isAvailable = true;
                        System.out.println("Vehicle returned successfully!");
                        break;

                    case 3:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 3);
        }
    }
}