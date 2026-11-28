class Battery {
    private int level = 50;

    public int getLevel() {
        return level;
    }

    public void setLevel(int value) {
        if (value >= 0 && value <= 100) {
            level = value;
        }
    }
}

class VisitorPass {
    private final String owner;
    private final int number;

    public VisitorPass(String owner, int number) {
        this.owner = owner;
        this.number = number;
    }

    public String getOwner() {
        return owner;
    }

    public int getNumber() {
        return number;
    }
}

record FlightCard(String flightNumber, String destination, int gate) {
}

public class Main {
    public static void main(String[] args) {

        // Завдання 1. Battery
        Battery battery = new Battery();

        battery.setLevel(150);
        System.out.println("Після значення 150: " + battery.getLevel());

        battery.setLevel(80);
        System.out.println("Після значення 80: " + battery.getLevel());

        // Завдання 2. VisitorPass
        VisitorPass pass = new VisitorPass("Іван", 407);

        System.out.println("Власник: " + pass.getOwner());
        System.out.println("Номер перепустки: " + pass.getNumber());

        // Завдання 3. FlightCard
        FlightCard flight = new FlightCard("KH101", "Варшава", 6);

        System.out.println("Рейс: " + flight.flightNumber());
        System.out.println("Пункт призначення: " + flight.destination());
        System.out.println("Вихід: " + flight.gate());
    }
}