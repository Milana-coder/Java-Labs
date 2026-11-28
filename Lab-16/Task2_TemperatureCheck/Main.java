public class Main {

    static void checkTemperature(int temperature) throws Exception {

        if (temperature > 80) {
            throw new Exception("Температура перевищує допустиму межу");
        }

        System.out.println("Температура в нормі: " + temperature + "°C");
    }

    public static void main(String[] args) {

        try {
            checkTemperature(65);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}