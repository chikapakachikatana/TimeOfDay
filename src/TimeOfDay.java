import java.util.Scanner;

public class TimeOfDay {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите час (0-23): ");
        int hour = scanner.nextInt();

        if (hour < 0 || hour > 23) {
            System.out.println("Ошибка: час должен быть в диапазоне от 0 до 23");
        } else if (hour >= 6 && hour <= 11) {
            System.out.println("Сейчас утро.");
        } else if (hour >= 12 && hour <= 17) {
            System.out.println("Сейчас день.");
        } else if (hour >= 18 && hour <= 21) {
            System.out.println("Сейчас вечер.");
        } else {
            System.out.println("Сейчас ночь.");
        }

        scanner.close();
    }
}