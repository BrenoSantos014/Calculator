import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double answer = 0;
        String result;

        System.out.println("Insert a first number: ");
        answer = scanner.nextDouble();

        System.out.println("Insert operator (+,-,* or /): ");
        char operator = scanner.next().charAt(0);

        do {
            System.out.println("Insert the new number:");
            double num = scanner.nextDouble();
            switch (operator) {
                case '+':
                    answer += num;
                    break;
                case '-':
                    answer -= num;
                    break;
                case '*':
                    answer *= num;
                    break;
                case '/':
                    if (num != 0) {
                        answer /= num;
                    } else {
                        System.out.println("ERROR: Cannot divide by zero");
                    }
                    break;
                default:
                    System.out.println("ERROR: Invalid operator");
            }
            System.out.println("Result: " + answer);
            System.out.println("Continue? (Yes/No): ");
            result = scanner.next().toLowerCase();
        } while (result.equals("Yes") || result.equals("y"));

        System.out.println("Resultado final: " + result);
        scanner.close();
    }
}