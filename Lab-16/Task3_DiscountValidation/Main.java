class InvalidDiscountException extends RuntimeException {

    InvalidDiscountException(String message) {
        super(message);
    }
}

public class Main {

    static void applyDiscount(int percent) {

        if (percent < 0 || percent > 50) {
            throw new InvalidDiscountException(
                    "Знижка повинна бути від 0 до 50 відсотків");
        }

        System.out.println("Знижку встановлено: " + percent + "%");
    }

    public static void main(String[] args) {

        try {
            applyDiscount(20);

        } catch (InvalidDiscountException e) {
            System.out.println(e.getMessage());
        }
    }
}