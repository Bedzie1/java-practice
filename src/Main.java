import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first number: ");
        int firstNumber = scanner.nextInt();

        System.out.println("Enter the second number: ");
        int secondNumber = scanner.nextInt();

        System.out.println("You entered: " + firstNumber + " and " + secondNumber);

        int sum = firstNumber + secondNumber;
        System.out.println(sum);
        }

}