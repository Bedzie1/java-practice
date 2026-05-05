import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("Would you like to add, subtract, multiply, or divide?");
            String operation = scanner.nextLine();

            System.out.println("Enter the first number: ");
            int firstNumber = scanner.nextInt();

            System.out.println("Enter the second number: ");
            int secondNumber = scanner.nextInt();

            int result = 0;

            if (operation.equals("add")) {
             result = firstNumber + secondNumber;
            }

            if (operation.equals("subtract")) {
                 result = firstNumber - secondNumber;
            }

            if (operation.equals("multiply")) {
                result = firstNumber * secondNumber;
            }

            if (operation.equals("divide")) {

                if (secondNumber == 0) {
                    System.out.println("Cannot divide by zero");
                } else {
                    result = firstNumber / secondNumber;
                }
            }

        System.out.println("The result is: " + result);

        }
}