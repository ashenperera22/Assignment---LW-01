import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your fisrt name: ");
        String firstname=scanner.next();

        System.out.println("Enter your middle name: ");
        String middlename=scanner.next();

        System.out.println("Enter your last name: ");
        String lastname=scanner.next();

        System.out.println("Your name is: ");
        System.out.println(lastname+","+firstname+" "+middlename.charAt(0));
    }
}
