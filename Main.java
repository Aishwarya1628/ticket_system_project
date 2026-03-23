import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        UserService userService = new UserService();
        TicketService ticketService = new TicketService();

        while(true) {
            System.out.println("\n1. Register\n2. Login\n3. View Tickets\n4. Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1 -> {
                    System.out.print("Username: ");
                    String u = sc.nextLine();
                    System.out.print("Password: ");
                    String p = sc.nextLine();
                    userService.register(u, p);
                }

                case 2 -> {
                    System.out.print("Username: ");
                    String lu = sc.nextLine();
                    System.out.print("Password: ");
                    String lp = sc.nextLine();
                    if(userService.login(lu, lp)) {
                        System.out.println("Login Successful!");
                    } else {
                        System.out.println("Invalid credentials");
                    }
                }

                case 3 -> ticketService.viewTickets();

                case 4 -> System.exit(0);
            }
        }
    }
}