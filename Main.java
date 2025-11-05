import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Car {
    private String carId;
    private String brand;
    private String model;
    private double basePricePerDay;
    private boolean isAvailable;

    public Car(String carId, String brand, String model, double basePricePerDay) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.basePricePerDay = basePricePerDay;
        this.isAvailable = true;
    }
    public String getCarId() {
        return carId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double calculatePrice(int rentalDays) {
        return basePricePerDay * rentalDays;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void rent() {
        isAvailable = false;
    }

    public void returnCar() {
        isAvailable = true;
    }
}

class Customer {
    private String customerId;
    private String name;

    public Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }
}

class Rental {
    private Car car;
    private Customer customer;
    private int days;

    public Rental(Car car, Customer customer, int days) {
        this.car = car;
        this.customer = customer;
        this.days = days;
    }

    public Car getCar() {
        return car;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getDays() {
        return days;
    }
}

class CarRentalSystem {
    private List<Car> cars;
    private List<Customer> customers;
    private List<Rental> rentals;

    public CarRentalSystem() {
        cars = new ArrayList<>();
        customers = new ArrayList<>();
        rentals = new ArrayList<>();
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void rentCar(Car car, Customer customer, int days) {
        if (car.isAvailable()) {
            car.rent();
            rentals.add(new Rental(car, customer, days));

        } else {
            System.out.println("Car is not available for rent.");
        }
    }

    public void returnCar(Car car) {
        car.returnCar();
        Rental rentalToRemove = null;
        for (Rental rental : rentals) {
            if (rental.getCar() == car) {
                rentalToRemove = rental;
                break;
            }
        }
        if (rentalToRemove != null) {
            rentals.remove(rentalToRemove);

        } else {
            System.out.println("Car was not rented.");
        }
    }

    public void menu() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("===== Car Rental System =====");
            System.out.println("1. Rent a Car");
            System.out.println("2. Return a Car");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (choice == 1) {
                System.out.println("\n== Rent a Car ==\n");
                System.out.print("Enter your name: ");
                String customerName = scanner.nextLine();

                System.out.println("\nAvailable Cars:");
                for (Car car : cars) {
                    if (car.isAvailable()) {
                        System.out.println(car.getCarId() + " - " + car.getBrand() + " " + car.getModel());
                    }
                }

                System.out.print("\nEnter the car ID you want to rent: ");
                String carId = scanner.nextLine();

                System.out.print("Enter the number of days for rental: ");
                int rentalDays = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                Customer newCustomer = new Customer("CUS" + (customers.size() + 1), customerName);
                addCustomer(newCustomer);

                Car selectedCar = null;
                for (Car car : cars) {
                    if (car.getCarId().equals(carId) && car.isAvailable()) {
                        selectedCar = car;
                        break;
                    }
                }

                if (selectedCar != null) {
                    double totalPrice = selectedCar.calculatePrice(rentalDays);
                    System.out.println("\n== Rental Information ==\n");
                    System.out.println("Customer ID: " + newCustomer.getCustomerId());
                    System.out.println("Customer Name: " + newCustomer.getName());
                    System.out.println("Car: " + selectedCar.getBrand() + " " + selectedCar.getModel());
                    System.out.println("Rental Days: " + rentalDays);
                    System.out.printf("Total Price: $%.2f%n", totalPrice);

                    System.out.print("\nConfirm rental (Y/N): ");
                    String confirm = scanner.nextLine();

                    if (confirm.equalsIgnoreCase("Y")) {
                        rentCar(selectedCar, newCustomer, rentalDays);
                        System.out.println("\nCar rented successfully.");
                    } else {
                        System.out.println("\nRental canceled.");
                    }
                } else {
                    System.out.println("\nInvalid car selection or car not available for rent.");
                }
            } else if (choice == 2) {
                System.out.println("\n== Return a Car ==\n");
                System.out.print("Enter the car ID you want to return: ");
                String carId = scanner.nextLine();

                Car carToReturn = null;
                for (Car car : cars) {
                    if (car.getCarId().equals(carId) && !car.isAvailable()) {
                        carToReturn = car;
                        break;
                    }
                }

                if (carToReturn != null) {
                    Customer customer = null;
                    for (Rental rental : rentals) {
                        if (rental.getCar() == carToReturn) {
                            customer = rental.getCustomer();
                            break;
                        }
                    }

                    if (customer != null) {
                        returnCar(carToReturn);
                        System.out.println("Car returned successfully by " + customer.getName());
                    } else {
                        System.out.println("Car was not rented or rental information is missing.");
                    }
                } else {
                    System.out.println("Invalid car ID or car is not rented.");
                }
            } else if (choice == 3) {
                break;
            } else {
                System.out.println("Invalid choice. Please enter a valid option.");
            }
        }

        System.out.println("\nThank you for using the Car Rental System!");
    }

}
public class Main{
    public static void main(String[] args) {
        CarRentalSystem rentalSystem = new CarRentalSystem();

        Car car1 = new Car("C001", "Toyota", "Camry", 60.0);
        Car car2 = new Car("C002", "Honda", "Accord", 70.0);
        Car car3 = new Car("C003", "Mahindra", "Thar", 150.0);
        Car car4 = new Car("C004", "Ford", "Mustang", 120.0);
        Car car5 = new Car("C005", "Hyundai", "Creta", 80.0);
        Car car6 = new Car("C006", "Kia", "Seltos", 85.0);
        Car car7 = new Car("C007", "Nissan", "Altima", 75.0);
        Car car8 = new Car("C008", "Chevrolet", "Malibu", 78.0);
        Car car9 = new Car("C009", "Volkswagen", "Jetta", 82.0);
        Car car10 = new Car("C010", "Skoda", "Octavia", 88.0);
        Car car11 = new Car("C011", "Renault", "Duster", 90.0);
        Car car12 = new Car("C012", "Jeep", "Compass", 110.0);
        Car car13 = new Car("C013", "MG", "Hector", 95.0);
        Car car14 = new Car("C014", "Tata", "Harrier", 100.0);
        Car car15 = new Car("C015", "Suzuki", "Ciaz", 65.0);
        Car car16 = new Car("C016", "Toyota", "Fortuner", 140.0);
        Car car17 = new Car("C017", "Honda", "City", 72.0);
        Car car18 = new Car("C018", "Mahindra", "XUV700", 130.0);
        Car car19 = new Car("C019", "Ford", "EcoSport", 76.0);
        Car car20 = new Car("C020", "Hyundai", "Venue", 74.0);
        Car car21 = new Car("C021", "Kia", "Carens", 92.0);
        Car car22 = new Car("C022", "Nissan", "Magnite", 68.0);
        Car car23 = new Car("C023", "Chevrolet", "Cruze", 79.0);
        Car car24 = new Car("C024", "Volkswagen", "Polo", 66.0);
        Car car25 = new Car("C025", "Skoda", "Rapid", 70.0);
        Car car26 = new Car("C026", "Renault", "Kiger", 67.0);
        Car car27 = new Car("C027", "Jeep", "Wrangler", 160.0);
        Car car28 = new Car("C028", "MG", "ZS EV", 125.0);
        Car car29 = new Car("C029", "Tata", "Nexon", 85.0);
        Car car30 = new Car("C030", "Suzuki", "Baleno", 64.0);
        Car car31 = new Car("C031", "Toyota", "Innova", 115.0);
        Car car32 = new Car("C032", "Honda", "Jazz", 69.0);
        Car car33 = new Car("C033", "Mahindra", "Scorpio", 135.0);
        Car car34 = new Car("C034", "Ford", "Figo", 62.0);
        Car car35 = new Car("C035", "Hyundai", "i20", 66.0);
        Car car36 = new Car("C036", "Kia", "Sonet", 77.0);
        Car car37 = new Car("C037", "Nissan", "Kicks", 83.0);
        Car car38 = new Car("C038", "Chevrolet", "Spark", 55.0);
        Car car39 = new Car("C039", "Volkswagen", "Taigun", 91.0);
        Car car40 = new Car("C040", "Skoda", "Kushaq", 93.0);
        Car car41 = new Car("C041", "Renault", "Triber", 58.0);
        Car car42 = new Car("C042", "Jeep", "Meridian", 145.0);
        Car car43 = new Car("C043", "MG", "Astor", 97.0);
        Car car44 = new Car("C044", "Tata", "Punch", 63.0);
        Car car45 = new Car("C045", "Suzuki", "Swift", 61.0);
        Car car46 = new Car("C046", "Toyota", "Yaris", 73.0);
        Car car47 = new Car("C047", "Honda", "Brio", 59.0);
        Car car48 = new Car("C048", "Mahindra", "Bolero", 105.0);
        Car car49 = new Car("C049", "Ford", "Endeavour", 138.0);
        Car car50 = new Car("C050", "Hyundai", "Tucson", 118.0);
        
    rentalSystem.addCar(car1);
    rentalSystem.addCar(car2);
    rentalSystem.addCar(car3);
    rentalSystem.addCar(car4);
    rentalSystem.addCar(car5);
    rentalSystem.addCar(car6);
    rentalSystem.addCar(car7);
    rentalSystem.addCar(car8);
    rentalSystem.addCar(car9);
    rentalSystem.addCar(car10);
    rentalSystem.addCar(car11);
    rentalSystem.addCar(car12);
    rentalSystem.addCar(car13);
    rentalSystem.addCar(car14);
    rentalSystem.addCar(car15);
    rentalSystem.addCar(car16);
    rentalSystem.addCar(car17);
    rentalSystem.addCar(car18);
    rentalSystem.addCar(car19);
    rentalSystem.addCar(car20);
    rentalSystem.addCar(car21);
    rentalSystem.addCar(car22);
    rentalSystem.addCar(car23);
    rentalSystem.addCar(car24);
    rentalSystem.addCar(car25);
    rentalSystem.addCar(car26);
    rentalSystem.addCar(car27);
    rentalSystem.addCar(car28);
    rentalSystem.addCar(car29);
    rentalSystem.addCar(car30);
    rentalSystem.addCar(car31);
    rentalSystem.addCar(car32);
    rentalSystem.addCar(car33);
    rentalSystem.addCar(car34);
    rentalSystem.addCar(car35);
    rentalSystem.addCar(car36);
    rentalSystem.addCar(car37);
    rentalSystem.addCar(car38);
    rentalSystem.addCar(car39);
    rentalSystem.addCar(car40);
    rentalSystem.addCar(car41);
    rentalSystem.addCar(car42);
    rentalSystem.addCar(car43);
    rentalSystem.addCar(car44);
    rentalSystem.addCar(car45);
    rentalSystem.addCar(car46);
    rentalSystem.addCar(car47);
    rentalSystem.addCar(car48);
    rentalSystem.addCar(car49);
    rentalSystem.addCar(car50);

        rentalSystem.menu();
    }
}