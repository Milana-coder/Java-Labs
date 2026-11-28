
class Monitor {
    private int brightness = 5;

    public int getBrightness() {
        return brightness;
    }

    public void setBrightness(int value) {
        if (value >= 0 && value <= 10) {
            brightness = value;
        }
    }
}

class TheaterTicket {
    private final String performance;
    private final int seatNumber;

    public TheaterTicket(String performance, int seatNumber) {
        this.performance = performance;
        this.seatNumber = seatNumber;
    }

    public String getPerformance() {
        return performance;
    }

    public int getSeatNumber() {
        return seatNumber;
    }
}
record BookInfo(String title, String author, int pages) {
}
public class Main {
    public static void main(String[] args) {

        // Завдання 1. Monitor
        Monitor monitor = new Monitor();

        monitor.setBrightness(15);
        System.out.println("Після значення 15: " + monitor.getBrightness());

        monitor.setBrightness(8);
        System.out.println("Після значення 8: " + monitor.getBrightness());

        // Завдання 2. TheaterTicket
        TheaterTicket ticket = new TheaterTicket("Лісова пісня", 24);

        System.out.println("Вистава: " + ticket.getPerformance());
        System.out.println("Місце: " + ticket.getSeatNumber());

        // Завдання 3. BookInfo
        BookInfo book = new BookInfo("Кобзар", "Тарас Шевченко", 320);

        System.out.println("Книга: " + book.title());
        System.out.println("Автор: " + book.author());
        System.out.println("Сторінок: " + book.pages());
    }
}
