import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        System.out.println(calc(input));
    }

    public static String calc(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }

        String[] parts = input.trim().split("\\s+");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Expression must contain two operands and one operator");
        }

        int left = parseOperand(parts[0]);
        int right = parseOperand(parts[2]);
        int result;

        switch (parts[1]) {
            case "+":
                result = left + right;
                break;
            case "-":
                result = left - right;
                break;
            case "*":
                result = left * right;
                break;
            case "/":
                result = left / right;
                break;
            default:
                throw new IllegalArgumentException("Unsupported operator");
        }

        return String.valueOf(result);
    }

    private static int parseOperand(String value) {
        int number;

        try {
            number = Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Operand must be an integer", e);
        }

        if (number < 1 || number > 10) {
            throw new IllegalArgumentException("Operand must be in range from 1 to 10");
        }

        return number;
    }
}
