import java.io.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class UserRegistry {
    private Map<UserIdentifier, User> usersMap;
    private int idCounter;

    public UserRegistry() {
        this.usersMap = new HashMap<>();
        this.idCounter = 1;
    }

    public void registerUser(String login, String password, LocalDateTime regDate) {
        for (UserIdentifier key : usersMap.keySet()) {
            if (key.getName().equalsIgnoreCase(login)) {
                System.out.println("Користувач [" + login + "] вже є у списку.");
                return;
            }
        }
        UserIdentifier id = new UserIdentifier(idCounter, login);
        User user = new User(id, password, regDate);
        usersMap.put(id, user);
        idCounter++;
    }

    public void saveToFile(String filePath) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(this.usersMap);
            oos.writeInt(this.idCounter);
            System.out.println("[Успіх] Базу користувачів збережено у файл: " + filePath);
        } catch (IOException e) {
            System.err.println("[Помилка збереження] " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadFromFile(String filePath) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            this.usersMap = (Map<UserIdentifier, User>) ois.readObject();
            this.idCounter = ois.readInt();
            System.out.println("[Успіх] Базу користувачів успішно відновлено з файлу.");
        } catch (FileNotFoundException e) {
            System.out.println("[Попередження] Файл не знайдено. Створено нову порожню базу.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("[Помилка відновлення даних] " + e.getMessage());
        }
    }

    public void displayAll() {
        if (usersMap.isEmpty()) {
            System.out.println("База даних порожня.");
            return;
        }
        usersMap.values().forEach(System.out::println);
    }
}