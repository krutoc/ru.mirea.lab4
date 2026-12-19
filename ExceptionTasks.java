import java.util.Scanner;

/** Демонстрационные задания по исключениям из практической работы № 18. */
public class ExceptionTasks {
    public static void main(String[] args) {
        int task = args.length == 1 ? Integer.parseInt(args[0]) : 0;
        if (task < 1 || task > 8) {
            System.out.println("Запуск: java ExceptionTasks <номер задания 1-8>");
            return;
        }
        try {
            switch (task) {
                case 1 -> task1();
                case 2 -> task2();
                case 3 -> task3();
                case 4 -> task4();
                case 5 -> task5();
                case 6 -> task6();
                case 7 -> task7();
                case 8 -> task8();
                default -> throw new AssertionError();
            }
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    // Задание 1: исключение возникает в методе без локального try-catch.
    private static void task1() {
        try {
            exceptionDemo();
        } catch (ArithmeticException e) {
            System.out.println("Исключение дошло до вызывающего кода: " + e);
        }
        System.out.println("2.0 / 0.0 = " + (2.0 / 0.0));
        System.out.println("0.0 / 0.0 = " + (0.0 / 0.0));
    }

    private static void exceptionDemo() {
        int zero = 0;
        System.out.println(2 / zero);
    }

    // Задание 2: обработка деления на ноль и неправильного целого числа.
    private static void task2() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введите целое число: ");
            int value = Integer.parseInt(scanner.next());
            System.out.println(2 / value);
        } catch (ArithmeticException e) {
            System.out.println("Попытка деления на ноль.");
        } catch (NumberFormatException e) {
            System.out.println("Введено некорректное целое число.");
        }
    }

    // Задание 3: специфичные исключения перехватываются до общего Exception.
    private static void task3() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введите целое число: ");
            int value = Integer.parseInt(scanner.next());
            System.out.println(2 / value);
        } catch (ArithmeticException e) {
            System.out.println("Деление на ноль.");
        } catch (NumberFormatException e) {
            System.out.println("Требуется целое число.");
        } catch (Exception e) {
            System.out.println("Другая ошибка: " + e.getMessage());
        }
    }

    // Задание 4: finally выполняется при любом исходе блока try.
    private static void task4() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введите целое число: ");
            int value = Integer.parseInt(scanner.next());
            System.out.println("2 / " + value + " = " + (2 / value));
        } catch (ArithmeticException e) {
            System.out.println("Деление на ноль.");
        } catch (NumberFormatException e) {
            System.out.println("Требуется целое число.");
        } finally {
            System.out.println("Блок finally выполнен.");
        }
    }

    // Задание 5: возбуждение и обработка именованного NullPointerException.
    private static void task5() {
        ThrowsDemo demo = new ThrowsDemo();
        try {
            demo.getDetails(null);
        } catch (NullPointerException e) {
            System.out.println("Перехвачено исключение: " + e.getMessage());
        }
    }

    // Задание 6: исключение возникает в getDetails и обрабатывается в вызывающем методе.
    private static void task6() {
        ThrowsDemo demo = new ThrowsDemo();
        try {
            demo.printMessage(null);
        } catch (NullPointerException e) {
            System.out.println("Не удалось получить данные: " + e.getMessage());
        }
    }

    // Задание 7: проверка пустой строки с передачей checked exception вызывающему коду.
    private static void task7() {
        ThrowsDemo demo = new ThrowsDemo();
        try {
            System.out.println(demo.getDetailsWithValidation(""));
        } catch (Exception e) {
            System.out.println("Исключение обработано: " + e.getMessage());
        }
    }

    // Задание 8: при ошибке ввода программа просит ввести ключ повторно.
    private static void task8() {
        ThrowsDemo demo = new ThrowsDemo();
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("Введите ключ (не пустой): ");
                String key = scanner.nextLine();
                try {
                    System.out.println(demo.getDetailsWithValidation(key));
                    return;
                } catch (Exception e) {
                    System.out.println("Ошибка: " + e.getMessage() + ". Повторите ввод.");
                }
            }
        }
    }

    private static final class ThrowsDemo {
        void getDetails(String key) {
            if (key == null) throw new NullPointerException("null key in getDetails");
        }

        String printMessage(String key) {
            getDetails(key);
            String message = "data for " + key;
            System.out.println(message);
            return message;
        }

        String getDetailsWithValidation(String key) throws Exception {
            if (key == null) throw new NullPointerException("null key in getDetails");
            if (key.isEmpty()) throw new Exception("Key set to empty string");
            return "data for " + key;
        }
    }
}
