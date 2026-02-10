package pachet;

import java.util.Scanner;

public class NewPeople extends People{

    private static int nextCarRented = 2;

    public static void addNewPeople(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Name:");
        String name = sc.nextLine();

        System.out.println("Last Name: ");
        String lastName = sc.nextLine();

        System.out.println("Phone Number: ");
        String newPhone = sc.nextLine();

        System.out.println("Email: ");
        String email = sc.nextLine();

        People newPeople = new People(name, lastName, nextCarRented, newPhone, email);

        System.out.println("New Rental Person added successfully!");
        System.out.println("Person details:");
        System.out.println(newPeople);
    }

}
