import java.util.Scanner;

public class NaturalNumbers {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter n: ");
            int n = sc.nextInt();

            int sum = n * (n + 1) / 2;

            System.out.println("Sum of first " + n + " natural numbers is: " + sum);
        }
    }
}