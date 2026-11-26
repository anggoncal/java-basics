public class Methoden {
    public static void main(String[] args) {
        printHello();

        System.out.println(getGreeting());

        String name = "Angel";
        System.out.println(printName(name));

        int sum = add(2, 6);
        System.out.println(sum);

        double area = calculateArea(2.3, 6.7);
        System.out.println(area);

        checkPositive(-5);
        checkPositive(10);

        System.out.println(isEven(5));

        System.out.println(printSum(3, 6));

        System.out.println("Addition: " + add1(10, 5));
        System.out.println("Subtraktion: " + subtract(20, 8));
        System.out.println("Multiplikation: " + multiply(4, 3));
        System.out.println("Division: " + divide(10, 4));
        System.out.println("Division: " + divide(10, 0));
    }

    //Easy 1
    public static void printHello(){
        System.out.println("Hello world");
    }

    //Easy 2
    public static String getGreeting(){
        return "Willkommen im Java-Kurs";
    }

    //Easy 3
    public static String printName(String name){
        return "Hello " + name;
    }

    //Medium 1
    public static int add(int num1, int num2){
        return num1 + num2;
    }

    //Medium 2
    public static double calculateArea(double db1, double db2){
        return db1 * db2;
    }

    //Medium 3
    public static void checkPositive(int number) {

        if (number < 0) {
            System.out.println("Negative Zahl");
            return;
        }

        System.out.println("Zahl ist nicht negativ");
    }

    // Bonus 1
    public static boolean isEven(int num){
        return num % 2 == 0;
    }

    //Bonus 2
    public static String printSum(int num1, int num2){
        return "Equals to: " + add(num1, num2);
    }

    //Bonus 3
    // Addition
    public static int add1(int a, int b) {
        return a + b;
    }

    // Subtraktion
    public static int subtract(int a, int b) {
        return a - b;
    }

    // Multiplikation
    public static int multiply(int a, int b) {
        return a * b;
    }

    // Division
    public static double divide(double a, double b) {

        if (b == 0) {
            System.out.println("Division durch 0 nicht möglich!");
            return Double.NaN;
        }

        return a / b;
    }
}
