
class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message);
    }
}

public class Main {

    static void withdraw(int balance, int amount)
            throws InsufficientBalanceException {

        if (amount > balance) {
            throw new InsufficientBalanceException(
                    "Недостатньо коштів на рахунку");
        }

        int remainder = balance - amount;
        System.out.println("Залишок: " + remainder + " грн");
    }

    public static void main(String[] args) {

        try {
            withdraw(1500, 600);

        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}
