import java.util.Scanner;

public class Operatoren {
    public static void main(String[] args) {
        //Easy 1
        int one = 1;
        int two = 2;
        System.out.println(one + two);

        //Easy 2
        boolean isEqual = one == two;
        if (isEqual) {
            System.out.println("Gleich");
        } else {
            System.out.println("Ungleich");
        }

        //Easy 3
        int num = 67;
        System.out.println(num > 0 && num < 100);

        //Medium 1
        int num1 = 57;
        int num2 = 8;
        int mod = num1 % num2;
        System.out.println(mod == 0 && mod > 0);

        //Medium 2
        int preis = 10;
        boolean rabatt = true;
        if (rabatt) {
            double neuPreis = preis * 0.9;
            System.out.println(neuPreis);
        } else {
            System.out.println(preis);
        }

        //Medium 3
        int num3 = 43;
        System.out.println((num3 % 2) == 0 || num3 > 50);

        //Bonus 1
        Scanner scanner = new Scanner(System.in);

        System.out.println("Gib eine Zahl ein:");
        int zahl = scanner.nextInt();

        if (zahl >= 10 && zahl <= 20 && zahl % 2 != 0) {
            System.out.println("Treffer!");
        } else {
            System.out.println("Kein Treffer");
        }

        //Bonus 2

        int a = 10;
        int b = 5;
        int c = 8;

        if ((a > b && b <= c) || c < 0) {
            System.out.println("Die Bedingung ist erfüllt.");
        } else {
            System.out.println("Die Bedingung ist nicht erfüllt.");
        }

        // Bonus 3

        System.out.println("Wie alt bist du?");
        int alter = scanner.nextInt();

        System.out.println("Bist du Mitglied? (true/false)");
        boolean mitglied = scanner.nextBoolean();

        if (alter >= 18 && mitglied) {
            System.out.println("Zugang erlaubt.");
        } else {
            System.out.println("Zugang verweigert.");
        }

        scanner.close();
    }
}