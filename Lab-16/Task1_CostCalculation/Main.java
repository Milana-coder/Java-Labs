public class Main {
    public static void main(String[] args) {

        String totalText = "600";
        String peopleText = "3";

        try {
            int total = Integer.parseInt(totalText);
            int people = Integer.parseInt(peopleText);

            int part = total / people;

            System.out.println("З одного учасника: " + part);

        } catch (NumberFormatException e) {
            System.out.println("Помилка: значення записано не цифрами");

        } catch (ArithmeticException e) {
            System.out.println("Помилка: кількість учасників не може дорівнювати нулю");

        } finally {
            System.out.println("Розрахунок завершено");
        }
    }
}