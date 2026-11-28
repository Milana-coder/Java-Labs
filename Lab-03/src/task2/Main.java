package task2;

public class Main {
    public static void main(String[] args) {

        double horizontalShift = -6.0;
        double verticalShift = 8.0;

        double horizontalAbs = Math.abs(horizontalShift);
        double verticalAbs = Math.abs(verticalShift);

        double routeLength = Math.sqrt(
                Math.pow(horizontalAbs, 2) +
                        Math.pow(verticalAbs, 2)
        );

        int maxValue = 2147483647;
        int overflow = maxValue + 1;
        long correctValue = (long) maxValue + 1;

        double precisionResult = 0.1 + 0.2;

        System.out.println("Модуль горизонтального зміщення: " + horizontalAbs);
        System.out.println("Модуль вертикального зміщення: " + verticalAbs);
        System.out.println("Довжина маршруту: " + routeLength);
        System.out.println("maxValue + 1 у типі int: " + overflow);
        System.out.println("maxValue + 1 у типі long: " + correctValue);
        System.out.println("0.1 + 0.2: " + precisionResult);
    }
}
