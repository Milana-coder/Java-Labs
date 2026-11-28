
class InvalidBatteryLevelException extends RuntimeException {
    InvalidBatteryLevelException(String message) {
        super(message);
    }
}

public class Main {

    static void checkBattery(int level) {

        if (level < 0 || level > 100) {
            throw new InvalidBatteryLevelException(
                    "Рівень заряду повинен бути від 0 до 100 відсотків");
        }

        System.out.println("Рівень заряду: " + level + "%");
    }

    public static void main(String[] args) {

        try {
            checkBattery(75);

        } catch (InvalidBatteryLevelException e) {
            System.out.println(e.getMessage());
        }
    }
}
