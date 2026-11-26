import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Array {
    static void main() {
        //Easy 1
        int[] zahlen = {1,2,3,4,5};
        for (int i = 0; i < zahlen.length; i++) {
            System.out.println(zahlen[i]);
        }

        //Easy 2
        String[] names = {"Angel", "Manuel", "Carmen", "Irene", "Helena"};
        for (String tempName:names) {
            System.out.println(tempName);
        }

        //Easy 3
        int[] quadraten = {2,4,6,8};
        for (int i = 0; i < quadraten.length; i++) {
            System.out.println(quadraten[i] * quadraten[i]);
        }

        //Medium 1
        int[] gerade = {1,2,3,4,5,6,7,8,9,10};
        for (int i = 0; i < gerade.length; i++) {
            if (gerade[i] % 2 == 0) {
                System.out.println(gerade[i]);
            }
        }
        for (int tempInt:gerade) {
            if (tempInt % 2 == 0) {
                System.out.println(tempInt);
            }
        }

        //Medium 2
        int[] summe = {2,3,6,7,8,9,2,3,5,6,5,3,32,5};
        int total = 0;
        for (int tempInt:summe) {
            total += tempInt;
        }
        System.out.println(total);

        //Medium 3
        String[] cities = {"Leipzig", "Sevilla", "Tokyo", "Madrid"};
        for (int i = 0; i < cities.length; i++) {
            System.out.println(i + ": " + cities[i]);
        }

        //Medium 4
        int[] zahlen2 = {4, -2, 7, 3, -5};

        int minimum = zahlen2[0];
        int maximum = zahlen2[0];

        for (int zahl : zahlen2) {
            if (zahl < minimum) {
                minimum = zahl;
            }

            if (zahl > maximum) {
                maximum = zahl;
            }
        }

        System.out.println("Minimum: " + minimum);
        System.out.println("Maximum: " + maximum);

        //Bonus 1
        int[] zahlen3 = {2,4,6,8,10};
        for (int i = 0; i < zahlen3.length; i++) {
            zahlen3[i] = zahlen3[i] * 2;
        }
        System.out.println(Arrays.toString(zahlen3));

        //Bonus 2
        String[] firstName = {"Angel", "Manuel", "Carmen", "Irene", "Helena"};
        String[] lastName = {"Gonzalez", "Garcia", "Perez", "Mueller", "Pfaller"};
        for (int i = 0; i < firstName.length; i++) {
            System.out.println(firstName[i] + " " + lastName[i]);
        }

        //Bonus 3
        Scanner scanner = new Scanner(System.in);

        System.out.print("Wie viele Ganzzahlen möchtest du eingeben? ");
        int anzahl = scanner.nextInt();
        int[] zahlen4 = new int[anzahl];

        for (int i = 0; i < zahlen4.length; i++) {
            System.out.print("Gib Zahl " + (i + 1) + " ein: ");
            zahlen4[i] = scanner.nextInt();
        }

        System.out.println("Deine Zahlen:");
        for (int zahl : zahlen4) {
            System.out.println(zahl);
        }

        scanner.close();

        //Bonus 4
        int[] noten = {45,89,78,57,90,36,82,50};
        int average = 0;
        for (int i = 0; i < noten.length; i++) {
            average += noten[i];
        }
        average /= noten.length;
        if (average >= 60) {
            System.out.println("Your average is " + average + ". Congrats! You passed.");
        } else {
            System.out.println("Your average is " + average + ". Sorry, but you failed.");
        }

        //Bonus 5
        int[] zahlen5 = new int[10];
        Random zufall = new Random();

        for (int i = 0; i < zahlen5.length; i++) {
            zahlen5[i] = zufall.nextInt(100) + 1;
        }

        System.out.println("Unsortiert: " + Arrays.toString(zahlen5));

        Arrays.sort(zahlen5);
        System.out.println("Sortiert: " + Arrays.toString(zahlen5));

        int minimum2 = zahlen5[0];
        int maximum2 = zahlen5[zahlen5.length - 1];

        int summe2 = 0;
        for (int zahl : zahlen5) {
            summe2 += zahl;
        }

        double durchschnitt = (double) summe2 / zahlen5.length;

        System.out.println("Minimum: " + minimum2);
        System.out.println("Maximum: " + maximum2);
        System.out.println("Durchschnitt: " + durchschnitt);
    }
}
