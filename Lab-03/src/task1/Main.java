package task1;
public class Main {
    public static void main(String[] args) {

        String courseName = "Java";
        String copiedName = courseName;
        String enteredName = "Java";

        boolean sameName = courseName.equals(enteredName);

        String note = null;

        if (note != null) {
            System.out.println(note);
        }

        System.out.println("Назва курсу: " + courseName);
        System.out.println("Скопійована назва: " + copiedName);
        System.out.println("Назви однакові: " + sameName);
        System.out.println("Перевірку примітки завершено");

        String scoreText = "9.7";
        double score = Double.parseDouble(scoreText);
        long roundedScore = Math.round(score);

        System.out.println("Точний бал: " + score);
        System.out.println("Округлений бал: " + roundedScore);
    }
}
