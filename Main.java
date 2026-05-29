import java.util.Scanner;

public class Main {

    private static final MyArrayList list = new MyArrayList();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("=== Перелік Масивів ===");

        while (running) {
            printMenu();
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1" -> handleAddEnd();
                case "2" -> handleAddByIndex();
                case "3" -> handleRemove();
                case "4" -> handleGet();
                case "5" -> System.out.println("Кількість елементів: " + list.size());
                case "6" -> System.out.println("Розмір буфера: " + list.capacity());
                case "7" -> System.out.println("Список: " + list);
                case "0" -> running = false;
                default -> System.out.println("Невідома команда. Спробуйте ще раз.");
            }

            System.out.println();
        }

        System.out.println("Завершення роботи.");
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("-------------------------------");
        System.out.println("1. Додати елемент в кінець");
        System.out.println("2. Додати елемент за індексом");
        System.out.println("3. Видалити елемент за індексом");
        System.out.println("4. Отримати елемент за індексом");
        System.out.println("5. Кількість елементів (size)");
        System.out.println("6. Розмір буфера (capacity)");
        System.out.println("7. Вивести весь список");
        System.out.println("0. Вийти");
        System.out.print("Ваш вибір: ");
    }

    private static void handleAddEnd() {
        System.out.print("Введіть значення: ");
        String value = scanner.nextLine().trim();
        if (value.isEmpty()) {
            System.out.println("Помилка: значення не може бути порожнім.");
            return;
        }
        list.add(parseValue(value));
        System.out.println("Додано: " + value);
    }

    private static void handleAddByIndex() {
        System.out.print("Введіть індекс: ");
        Integer index = readInt();
        if (index == null) return;

        System.out.print("Введіть значення: ");
        String value = scanner.nextLine().trim();
        if (value.isEmpty()) {
            System.out.println("Помилка: значення не може бути порожнім.");
            return;
        }

        try {
            list.add(index, parseValue(value));
            System.out.println("Вставлено " + value + " на позицію " + index);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static void handleRemove() {
        System.out.print("Введіть індекс для видалення: ");
        Integer index = readInt();
        if (index == null) return;

        try {
            Object removed = list.get(index);
            list.remove(index);
            System.out.println("Видалено елемент: " + removed);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static void handleGet() {
        System.out.print("Введіть індекс: ");
        Integer index = readInt();
        if (index == null) return;

        try {
            System.out.println("Елемент[" + index + "] = " + list.get(index));
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static Integer readInt() {
        String line = scanner.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            System.out.println("Помилка: введіть ціле число.");
            return null;
        }
    }

    private static Object parseValue(String raw) {
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException e1) {
            try {
                return Double.parseDouble(raw);
            } catch (NumberFormatException e2) {
                return raw;
            }
        }
    }
}