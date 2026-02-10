package pachet;

import java.util.Scanner;

public class NewCars extends Cars {

    private static int nextCarId = 2;

    public NewCars(String name, String price, int id, int year, double engine) {
        super(name, price, id, year, engine);
    }

    public static void addNewCar() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Car Brand:");
        String brand = sc.nextLine();

        System.out.println("Year: ");
        int newYear = sc.nextInt();
        sc.nextLine();

        System.out.println("Price: ");
        String newPrice = sc.nextLine();

        System.out.println("Engine Size: ");
        double engineSize = sc.nextDouble();
        sc.nextLine();
        Cars newCar = new Cars(brand, newPrice, nextCarId, newYear, engineSize);
        nextCarId++;

        System.out.println("New car added successfully!");
        System.out.println("Car details:");
        System.out.println(newCar);
    }
}