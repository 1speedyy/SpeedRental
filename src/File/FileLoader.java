package File;

import pachet.Cars;
import pachet.People;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileLoader {
    private static final String CARS_FILE = "src/cars.txt";
    private static final String PEOPLE_FILE = "src/people.txt";

    public static void loadCarsFromFile() {

        try (BufferedReader br = new BufferedReader(new FileReader(CARS_FILE))) {
            String line;
            boolean firstLine = true;
            int count = 0;

            Cars.allCars.clear();

            while ((line = br.readLine()) != null) {

                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                String[] data = line.split(",");

                if (data.length >= 6) {
                    try {
                        int carId = Integer.parseInt(data[0].trim());
                        String name = data[1].trim();
                        String price = data[2].trim();
                        int year = Integer.parseInt(data[3].trim());
                        double engine = Double.parseDouble(data[4].trim());
                        boolean available = Integer.parseInt(data[5].trim()) == 1;

                        Cars car = new Cars(name, price, carId, year, engine);
                        car.available = available;
                        Cars.allCars.add(car);

                        count++;
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }
                } else {
                    System.out.println("Format invalid (astept 6 campuri, primit " + data.length + ")");
                }
            }


        } catch (IOException e) {
            System.out.println("EROARE la citirea fisierului cu masini!");
            System.out.println("Mesaj: " + e.getMessage());


            java.io.File file = new java.io.File(CARS_FILE);
            if (file.exists()) {
                System.out.println("Cale absoluta: " + file.getAbsolutePath());
            }


            System.out.println("\n Incarcare masini implicite...\n");
            loadDefaultCars();
        }
    }

    public static void loadPeopleFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(PEOPLE_FILE))) {
            String line;
            boolean firstLine = true;
            int count = 0;

            People.allPeople.clear();

            while ((line = br.readLine()) != null) {
                System.out.println("Citesc linie: " + line);

                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                String[] data = line.split(",");
                if (data.length >= 5) {
                    try {
                        String name = data[0].trim();
                        String lastName = data[1].trim();
                        int carId = Integer.parseInt(data[2].trim());
                        String phone = data[3].trim();
                        String email = data[4].trim();

                        People person = new People(name, lastName, carId, phone, email);
                        People.allPeople.add(person);

                        count++;
                        System.out.println("Adaugat: " + name + " " + lastName);
                    } catch (NumberFormatException e) {
                        System.out.println("Eroare la parsare: " + line);
                        e.printStackTrace();
                    }
                } else {
                    System.out.println("Format invalid (astept 5 campuri, primit " + data.length + ")");
                }
            }


        } catch (IOException e) {

            System.err.println("EROARE la citirea fișierului cu persoane!");


            System.out.println("\n Incarcare persoane implicite...\n");
            loadDefaultPeople();
        }
    }

    private static void loadDefaultCars() {

        Cars.allCars.clear();

    }


    private static void loadDefaultPeople() {


        People.allPeople.clear();

        People.allPeople.add(new People("Popescu", "Ion", 1, "0741258901", "popescu.ion@gmail.com"));
        System.out.println("  1. Adăugat: Popescu Ion");

        People.allPeople.add(new People("Ionescu", "Maria", 0, "0742369852", "maria.ionescu@yahoo.com"));
        System.out.println("  2. Adăugat: Ionescu Maria");


    }

    public static void saveCarsToFile() {
        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(CARS_FILE))) {

            writer.println("car_id,name,price,year,engine,available");


            for (int i = 0; i < Cars.allCars.size(); i++) {
                Cars car = (Cars) Cars.allCars.get(i);
                writer.println(car.getId() + "," +
                        car.name + "," +
                        car.price + "," +
                        car.year + "," +
                        car.engine + "," +
                        (car.available ? "1" : "0"));
            }

            System.out.println("Masini salvate in " + CARS_FILE);

        } catch (IOException e) {
            System.err.println("Eroare la salvarea masinilor: " + e.getMessage());
        }
    }


    public static void savePeopleToFile() {
        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(PEOPLE_FILE))) {

            writer.println("name,last_name,car_id,phone_number,email");

            for (int i = 0; i < People.allPeople.size(); i++) {
                People person = (People) People.allPeople.get(i);
                writer.println(person.getName() + "," +
                        person.getLastName() + "," +
                        person.getCar_id() + "," +
                        person.getPhoneNumber() + "," +
                        person.getEmail());
            }

            System.out.println("Persoane salvate in " + PEOPLE_FILE);

        } catch (IOException e) {
            System.err.println("Eroare la salvarea persoanelor: " + e.getMessage());
        }
    }
}