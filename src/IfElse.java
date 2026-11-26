import java.util.Scanner;

public class IfElse {
    public static void main(String[] args) {
        //Easy 1
        int age = 28;
        if (age >= 18) {
            System.out.println("Volljaehrig");
        }

        //Easy 2
        boolean isRaining = false;

        if (isRaining) {
            System.out.println("Nimm einen Regenschirm");
        } else {
            System.out.println("Kein Regenschirm nötig");
        }

        //Easy 3
        String city = "Sevilla";
        if (city.equals("Berlin")){
            System.out.println("Hauptstadt");
        }

        //Medium 1
        int score = 34;
        boolean hasTicket = true;

        if (score >= 50 && hasTicket){
            System.out.println("Eintritt frei");
        } else {
            System.out.println("Bitte gehe");
        }

        //Medium 2
        int temperature = 23;

        if (temperature >= 30){
            System.out.println("Heiss");
        } else if (temperature >= 20) {
            System.out.println("Warm");
        } else if (temperature >= 10) {
            System.out.println("Kuehl");
        } else {
            System.out.println("Kalt");
        }

        //Medium 3
        int number = 7;
        String parity = (number % 2 == 0) ? "Gerade" : "Ungerade";
        System.out.println(parity);

        //Bonus 1
        Scanner scanner = new Scanner(System.in);

        System.out.println("Gib deinen Namen ein:");
        String name = scanner.nextLine();

        if (name.isBlank()) {
            System.out.println("Ungültiger Name");
        } else {
            System.out.println("Hallo, " + name);
        }

        // Bonus 2
        double x = 0.1 + 0.2;
        double epsilon = 0.000001;

        if (Math.abs(x - 0.3) < epsilon) {
            System.out.println("Fast 0.3");
        } else {
            System.out.println("Nicht gleich 0.3");
        }

        // Bonus 3
        System.out.println("Gib deinen Benutzernamen ein:");
        String username = scanner.nextLine();

        System.out.println("Gib dein Alter ein:");
        int age1 = scanner.nextInt();

        register(username, age1);

        scanner.close();
    }

    // Methode register
    public static void register(String username, int age) {

        if (username == null || username.isBlank()) {
            System.out.println("Ungültiger Benutzername");
            return;
        }

        if (age < 18) {
            System.out.println("Du bist zu jung.");
            return;
        }

        System.out.println("Registrierung erfolgreich!");
    }
}
