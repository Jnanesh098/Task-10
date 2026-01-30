public class ExceptionHandlingDemo {

    // Method that throws custom exception
    public static void withdraw(double balance, double amount)
            throws InvalidAmountException {

        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero");
        }

        if (amount > balance) {
            throw new InvalidAmountException("Insufficient balance");
        }

        balance -= amount;
        System.out.println("Withdrawal successful. Remaining balance: " + balance);
    }

    public static void main(String[] args) {

        double balance = 5000;

        try {
            // Runtime exception example
            int result = 10 / 2;
            System.out.println("Result: " + result);

            // Custom exception example
            withdraw(balance, 6000);

        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception: " + e.getMessage());

        } catch (InvalidAmountException e) {
            System.out.println("Custom Exception: " + e.getMessage());

        } finally {
            // Cleanup code
            System.out.println("Transaction process completed");
        }
    }
}
