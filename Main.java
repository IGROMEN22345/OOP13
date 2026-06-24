import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserRegistry registry = new UserRegistry();

        System.out.println("=== Система керування користувачами ===");
        System.out.print("Бажаєте відновити базу користувачів з файлу? (yes/no): ");
        String answer = scanner.nextLine().trim().toLowerCase();

        if (answer.equals("yes") || answer.equals("y")) {
            System.out.print("Введіть шлях до файлу (наприклад, users.dat): ");
            String path = scanner.nextLine();
            registry.loadFromFile(path);
        } else {
            System.out.println("Створюється нова база даних. Додаємо стартових користувачів...");
            registry.registerUser("alex", "111", LocalDateTime.now());
            registry.registerUser("olena", "222", LocalDateTime.now());
        }

        System.out.println("\nПоточний список користувачів у системі:");
        registry.displayAll();

        System.out.println("\n[Робота програми...] Додамо ще одного користувача 'new_user'...");
        registry.registerUser("new_user", "pass333", LocalDateTime.now());

        System.out.print("\nБажаєте зберегти поточний стан користувачів у файл перед виходом? (yes/no): ");
        String saveAnswer = scanner.nextLine().trim().toLowerCase();

        if (saveAnswer.equals("yes") || saveAnswer.equals("y")) {
            System.out.print("Введіть шлях для збереження файлу (наприклад, users.dat): ");
            String path = scanner.nextLine();
            registry.saveToFile(path);
        }

        System.out.println("Програму завершено. До побачення!");
        scanner.close();
    }
}