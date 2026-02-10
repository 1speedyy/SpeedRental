package pachet;

import GUI.UserGUI;

import java.util.Scanner;

public class UserMenu {

    public static void showMenu(Scanner sc) {
        int option;
        do {
            System.out.println("\nMENIU USER ");
            System.out.println("1. Vezi masinile");
            System.out.println("2. Calculeaza pret");
            System.out.println("3. Inchiriaza masina");
            System.out.println("0. Logout");
            System.out.print("Alege: ");
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    viewAvailableCars();
                    break;
                case 2:
                    calculateRentalPrice(sc);
                    break;
                case 3:
                    rentCar(sc);
                    break;
                case 0:
                    System.out.println("Logging out...");
                    break;
                default:
                    System.out.println("Optiune invalida!");
            }
        } while (option != 0);
    }

    private static void viewAvailableCars() {
        System.out.println("\n MASINI VALABILE ");
        boolean foundAvailable = false;
        for (int i = 0; i < Cars.allCars.size(); i++) {
            Cars car = (Cars) Cars.allCars.get(i);
            if (car.available) {
                System.out.println("\nCar #" + (i + 1));
                System.out.println(car.toString());
                System.out.println("------------------------");
                foundAvailable = true;
            }
        }
        if (!foundAvailable) {
            System.out.println("Nu sunt masini disponibile momentan.");
        }
    }

    private static void calculateRentalPrice(Scanner sc) {
        viewAvailableCars();
        System.out.print("\nEnter Car ID to calculate price: ");
        int carId = sc.nextInt();
        System.out.print("Enter number of days: ");
        int days = sc.nextInt();
        sc.nextLine();

        Cars selectedCar = findCarById(carId);
        if (selectedCar != null && selectedCar.available) {
            // Extragem prețul zilnic din string (ex: "120$/Day" -> 120)
            String priceStr = selectedCar.price.replaceAll("[^0-9]", "");
            int dailyPrice = Integer.parseInt(priceStr);
            int totalPrice = dailyPrice * days;

            System.out.println("\n===== RENTAL CALCULATION =====");
            System.out.println("Car: " + selectedCar.name);
            System.out.println("Daily Price: $" + dailyPrice);
            System.out.println("Number of Days: " + days);
            System.out.println("TOTAL PRICE: $" + totalPrice);
            System.out.println("==============================");
        } else {
            System.out.println("Car not available or not found!");
        }
    }

    private static void rentCar(Scanner sc) {
        viewAvailableCars();
        System.out.print("\nEnter Car ID to rent: ");
        int carId = sc.nextInt();
        sc.nextLine();

        Cars selectedCar = findCarById(carId);
        if (selectedCar != null && selectedCar.available) {
            System.out.print("Enter your name: ");
            String name = sc.nextLine();
            System.out.print("Enter your last name: ");
            String lastName = sc.nextLine();
            System.out.print("Enter your phone: ");
            String phone = sc.nextLine();
            System.out.print("Enter your email: ");
            String email = sc.nextLine();

            selectedCar.available = false;
            People renter = new People(name, lastName, carId, phone, email);

            System.out.println("\n✓ Car rented successfully!");
            System.out.println("Rental details:");
            System.out.println(renter.toString());
        } else {
            System.out.println("Car not available or not found!");
        }
    }

    private static Cars findCarById(int id) {
        for (int i = 0; i < Cars.allCars.size(); i++) {
            Cars car = (Cars) Cars.allCars.get(i);
            if (car.getId() == id) {
                return car;
            }
        }
        return null;
    }
}