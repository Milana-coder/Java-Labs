
public class Main {
    public static void main(String[] args) {

        String[] products = { "Ноутбук", "Миша", "Клавіатура" };

        String indexText = "5";

        try {
            int index = Integer.parseInt(indexText);
            System.out.println("Обраний товар: " + products[index]);

        } catch (NumberFormatException e) {
            System.out.println("Помилка: номер потрібно записати цифрами");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Помилка: товару з таким номером немає");

        } finally {
            System.out.println("Вибір товару завершено");
        }
    }
}
