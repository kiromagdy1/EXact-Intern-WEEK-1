import java.io.PrintStream;

public class WEEK1 {

    public static void main(String[] args) {
        runHelloCalculator();
        runVariableTypes();
        runTypeCasting();
        runStringExplorer();
        runBankAccount();
    }

    // ==============================
    // Task 1 — Hello Calculator
    // ==============================
    private static void runHelloCalculator() {
        int a = 15;
        int b = 4;

        System.out.println("=== Hello Calculator ===");
        System.out.printf("a = %d, b = %d%n", a, b);
        System.out.printf("Sum: %d%n", a + b);
        System.out.printf("Difference: %d%n", a - b);
        System.out.printf("Product: %d%n", a * b);
        System.out.printf("Integer Division: %d%n", a / b);
        System.out.printf("Modulo: %d%n", a % b);
        System.out.printf("Divisible? %b%n%n", a % b == 0);
    }

    // ==============================
    // Task 2 — Variable Types
    // ==============================
    private static void runVariableTypes() {
        System.out.println("=== Variable Types ===");

        byte byteVal = 10;
        short shortVal = 100;
        int intVal = 1000;
        long longVal = 10_000L;
        float floatVal = 5.5f;
        double doubleVal = 10.99;
        char charVal = 'A';
        boolean boolVal = true;

        System.out.printf("byte: %d, short: %d, int: %d, long: %d%n",
                byteVal, shortVal, intVal, longVal);
        System.out.printf("float: %.2f, double: %.2f%n", floatVal, doubleVal);
        System.out.printf("char: %c%n", charVal);
        System.out.printf("boolean: %b%n", boolVal);

        final int MAX_SCORE = 100;
        System.out.printf("Max Score (constant): %d%n%n", MAX_SCORE);
    }

    // ==============================
    // Task 3 — Type Casting
    // ==============================
    private static void runTypeCasting() {
        System.out.println("=== Type Casting ===");

        double price = 29.99;
        int castedPrice = (int) price;

        System.out.printf("Original double: %.2f%n", price);
        System.out.printf("Casted to int: %d%n", castedPrice);

        int intDivision = 7 / 2;
        double doubleDivision = 7 / 2.0;

        System.out.printf("7 / 2 (int): %d%n", intDivision);
        System.out.printf("7 / 2 (double): %.2f%n", doubleDivision);

        String numberString = "42";
        int parsedNumber = Integer.parseInt(numberString);

        System.out.printf("Parsed integer: %d%n%n", parsedNumber);
    }

    // ==============================
    // Task 4 — String Explorer
    // ==============================
    private static void runStringExplorer() {
        System.out.println("=== String Explorer ===");

        String fullName = "Kiro Magdy";

        System.out.printf("Original: %s%n", fullName);
        System.out.printf("Length: %d%n", fullName.length());
        System.out.printf("Uppercase: %s%n", fullName.toUpperCase());
        System.out.printf("Lowercase: %s%n", fullName.toLowerCase());
        System.out.printf("First character: %c%n", fullName.charAt(0));
        System.out.printf("Last character: %c%n", fullName.charAt(fullName.length() - 1));

        String reversed = new StringBuilder(fullName).reverse().toString();
        PrintStream printf = System.out.printf("Reversed: %s%n", reversed);

        System.out.printf("Contains space: %b%n%n", fullName.contains(" "));
    }

    // ==============================
    // Task 5 — Bank Account
    // ==============================
    private static void runBankAccount() {
        System.out.println("=== Bank Account ===");

        String accountHolder = "Kiro Magdy";
        long accountNumber = 123456789L;
        double balance = 5000.75;
        boolean isActive = true;

        System.out.printf("Account Holder: %s%n", accountHolder);
        System.out.printf("Account Number: %d%n", accountNumber);
        System.out.printf("Balance: %.2f%n", balance);
        System.out.printf("Account Active: %b%n", isActive);
    }
}