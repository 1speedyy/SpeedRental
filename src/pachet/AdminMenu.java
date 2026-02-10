package pachet;

import java.util.Scanner;

public class AdminMenu {

    public static void showMenu(Scanner sc) {
        int option;
        do {
            System.out.println("\n MENIU ADMIN ");
            System.out.println("1. Vezi Masinile");
            System.out.println("2. Vezi Persoanele");
            System.out.println("3. Adauga Masini");
            System.out.println("4. Sterge Masini");
            System.out.println("5. Schimba Pret");
            System.out.println("6. Schimba disponibilitatea");
            System.out.println("0. Logout");
            System.out.print("Alege: ");
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    System.out.println(Cars.displayCars());
                    break;
                case 2:
                    System.out.println(People.displayPeople());
                    break;
                case 3:
                    break;
                case 4:
                    deleteCar(sc);
                    break;
                case 5:
                    changeCarPrice(sc);
                    break;
                case 6:
                    changeCarAvailability(sc);
                    break;
                case 0:
                    System.out.println("Iesire...");
                    break;
                default:
                    System.out.println("Optiune invalida!");
            }
        } while (option != 0);
    }

    private static void deleteCar(Scanner sc) {
        System.out.println(Cars.displayCars());
        System.out.print("\nCar ID de sters: ");
        int carId = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < Cars.allCars.size(); i++) {
            Cars car = (Cars) Cars.allCars.get(i);
            if (car.getId() == carId) {
                Cars.allCars.remove(i);
                System.out.println("Masina stearsa cu succes!");
                return;
            }
        }
        System.out.println("Masina nu exista!");
    }

    private static void changeCarPrice(Scanner sc) {
        System.out.println(Cars.displayCars());
        System.out.print("\nCar ID pentru pret: ");
        int carId = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < Cars.allCars.size(); i++) {
            Cars car = (Cars) Cars.allCars.get(i);
            if (car.getId() == carId) {
                System.out.print("Noul Pret: ");
                String newPrice = sc.nextLine();
                car.price = newPrice;
                System.out.println("Pretul s-a schimbat cu succes!");
                System.out.println("Detalii:");
                System.out.println(car.toString());
                return;
            }
        }
        System.out.println("Masina nu exista!");
    }

    private static void changeCarAvailability(Scanner sc) {
        System.out.println(Cars.displayCars());
        System.out.print("\nCar ID Disponibilitate: ");
        int carId = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < Cars.allCars.size(); i++) {
            Cars car = (Cars) Cars.allCars.get(i);
            if (car.getId() == carId) {
                car.available = !car.available;
                System.out.println("Disponibilitate schimbata!");
                System.out.println("Masina este: " + (car.available ? "VALABILA" : "INDISPONIBILA"));
                return;
            }
        }
        System.out.println("Masina nu exista!");
    }
}