import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter length in centimeter: ");
        float cm = scanner.nextFloat();

        double inches = cm /2.54;

        double feets = cm / 30.48;

        System.out.println("inches: "+inches);
        System.out.println("Feets: "+feets);
    }
}
