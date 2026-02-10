import pachet.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Cars c2 = new Cars("Mercedes", "150$/Day", 2, 2020, 3.0);
        Cars c3 = new Cars("Audi", "130$/Day", 3, 2019, 2.5);

        boolean running = true;
        while (running) {
            System.out.println("\nLOGIN SCREEN ");
            System.out.print("Nume: ");
            String username = sc.nextLine();
            System.out.print("Parola: ");
            String password = sc.nextLine();

            User user = AuthSystem.login(username, password);

            if (user != null) {
                System.out.println("\nLogare cu succes! Bun venit, " + user.getUsername());
                System.out.println("Rol: " + user.getRole());

                if (user.isAdmin()) {
                    AdminMenu.showMenu(sc);
                } else {
                    UserMenu.showMenu(sc);
                }

            }
        }

        sc.close();
    }
}