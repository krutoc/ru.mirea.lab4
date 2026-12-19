import java.io.IOException;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

/** Рекурсивные задачи из практической работы № 8. Запуск: java RecursionTasks <номер 1-17>. */
public class RecursionTasks {
    private record MaxCount(long maximum, long count) {}

    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.out.println("Запуск: java RecursionTasks <номер задания 1-17>");
            return;
        }
        int task = Integer.parseInt(args[0]);
        switch (task) {
            case 1 -> triangularSequence((int) readLong());
            case 2 -> printToN((int) readLong());
            case 3 -> printRange(readLong(), readLong());
            case 4 -> {
                int k = (int) readLong();
                int sum = (int) readLong();
                System.out.println(countKDigitNumbers(k, sum, 0, new HashMap<>()));
            }
            case 5 -> System.out.println(sumDigits(readLong()));
            case 6 -> {
                long n = readLong();
                System.out.println(isPrime(n, 2) ? "YES" : "NO");
            }
            case 7 -> factorize(readLong(), 2);
            case 8 -> {
                String word = readToken();
                System.out.println(isPalindrome(word, 0, word.length() - 1) ? "YES" : "NO");
            }
            case 9 -> {
                int zeros = (int) readLong();
                int ones = (int) readLong();
                System.out.println(countBinarySequences(zeros, ones, new HashMap<>()));
            }
            case 10 -> System.out.println(reverseNumber(readLong(), 0));
            case 11 -> System.out.println(countOnesUntilDoubleZero());
            case 12 -> printOddNumbers();
            case 13 -> printOddPositions();
            case 14 -> printDigitsLeftToRight(readLong());
            case 15 -> printDigitsRightToLeft(readLong());
            case 16 -> {
                MaxCount result = maximumCount();
                System.out.println(result.count());
            }
            case 17 -> System.out.println(maximumValue());
            default -> System.out.println("Номер задания должен быть от 1 до 17.");
        }
    }

    // Задание 1: один цикл, который формирует треугольную последовательность.
    private static void triangularSequence(int n) {
        int value = 1;
        int occurrences = 0;
        for (int i = 0; i < n; i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(value);
            occurrences++;
            if (occurrences == value) {
                value++;
                occurrences = 0;
            }
        }
        System.out.println();
    }

    // Задание 2.
    private static void printToN(int current) {
        if (current <= 0) return;
        printFromOne(current, 1);
        System.out.println();
    }

    private static void printFromOne(int n, int current) {
        if (current > n) return;
        System.out.print(current + (current == n ? "" : " "));
        printFromOne(n, current + 1);
    }

    // Задание 3.
    private static void printRange(long a, long b) {
        printRangeStep(a, b, a <= b ? 1 : -1);
        System.out.println();
    }

    private static void printRangeStep(long value, long end, long step) {
        System.out.print(value);
        if (value == end) return;
        System.out.print(" ");
        printRangeStep(value + step, end, step);
    }

    // Задание 4: рекурсивный перебор цифр с мемоизацией.
    private static BigInteger countKDigitNumbers(int k, int remaining, int position,
                                                 Map<String, BigInteger> memo) {
        if (k <= 0 || remaining < 0 || remaining > 9 * (k - position)) return BigInteger.ZERO;
        if (position == k) return remaining == 0 ? BigInteger.ONE : BigInteger.ZERO;
        String key = position + ":" + remaining;
        BigInteger cached = memo.get(key);
        if (cached != null) return cached;
        int firstDigit = position == 0 ? 1 : 0;
        BigInteger result = BigInteger.ZERO;
        for (int digit = firstDigit; digit <= 9 && digit <= remaining; digit++) {
            result = result.add(countKDigitNumbers(k, remaining - digit, position + 1, memo));
        }
        memo.put(key, result);
        return result;
    }

    // Задание 5.
    private static long sumDigits(long n) {
        n = Math.abs(n);
        if (n < 10) return n;
        return n % 10 + sumDigits(n / 10);
    }

    // Задание 6: рекурсивный перебор возможных делителей до sqrt(n).
    private static boolean isPrime(long n, long divisor) {
        if (n < 2) return false;
        if (divisor > n / divisor) return true;
        if (n % divisor == 0) return false;
        return isPrime(n, divisor == 2 ? 3 : divisor + 2);
    }

    // Задание 7: простые множители выводятся сразу, в неубывающем порядке.
    private static void factorize(long n, long divisor) {
        if (n <= 1) {
            System.out.println();
            return;
        }
        if (divisor > n / divisor) {
            System.out.println(n);
        } else if (n % divisor == 0) {
            System.out.print(divisor + " ");
            factorize(n / divisor, divisor);
        } else {
            factorize(n, divisor == 2 ? 3 : divisor + 2);
        }
    }

    // Задание 8.
    private static boolean isPalindrome(String word, int left, int right) {
        if (left >= right) return true;
        return word.charAt(left) == word.charAt(right) && isPalindrome(word, left + 1, right - 1);
    }

    // Задание 9: рекуррентное разбиение по последнему символу; результат может быть большим.
    private static BigInteger countBinarySequences(int zeros, int ones, Map<String, BigInteger> memo) {
        if (zeros < 0 || ones < 0 || zeros > ones + 1) return BigInteger.ZERO;
        if (zeros == 0) return BigInteger.ONE;
        if (ones == 0) return zeros == 1 ? BigInteger.ONE : BigInteger.ZERO;
        String key = zeros + ":" + ones;
        BigInteger cached = memo.get(key);
        if (cached != null) return cached;
        BigInteger result = countBinarySequences(zeros, ones - 1, memo)
                .add(countBinarySequences(zeros - 1, ones - 1, memo));
        memo.put(key, result);
        return result;
    }

    // Задание 10: только целочисленная арифметика и рекурсивный вызов.
    private static long reverseNumber(long n, long reversed) {
        if (n == 0) return reversed;
        return reverseNumber(n / 10, reversed * 10 + n % 10);
    }

    // Задание 11: чтение и рекурсивные методы без параметров и глобального счетчика.
    private static int countOnesUntilDoubleZero() throws IOException {
        long value = readLong();
        if (value == 0) return countAfterFirstZero();
        return (value == 1 ? 1 : 0) + countOnesUntilDoubleZero();
    }

    private static int countAfterFirstZero() throws IOException {
        long value = readLong();
        if (value == 0) return 0;
        return (value == 1 ? 1 : 0) + countOnesUntilDoubleZero();
    }

    // Задание 12: читает числа до нуля, печатает нечетные.
    private static void printOddNumbers() throws IOException {
        long value = readLong();
        if (value == 0) return;
        if (value % 2 != 0) System.out.println(value);
        printOddNumbers();
    }

    // Задание 13: взаимная рекурсия пропускает каждое второе число.
    private static void printOddPositions() throws IOException {
        long value = readLong();
        if (value == 0) return;
        System.out.println(value);
        skipEvenPosition();
    }

    private static void skipEvenPosition() throws IOException {
        long value = readLong();
        if (value == 0) return;
        printOddPositions();
    }

    // Задание 14.
    private static void printDigitsLeftToRight(long n) {
        if (n >= 10) printDigitsLeftToRight(n / 10);
        System.out.println(n % 10);
    }

    // Задание 15.
    private static void printDigitsRightToLeft(long n) {
        System.out.println(n % 10);
        if (n >= 10) printDigitsRightToLeft(n / 10);
    }

    // Задание 16: запись результата через объект, без глобальных переменных и параметров.
    private static MaxCount maximumCount() throws IOException {
        long value = readLong();
        if (value == 0) return new MaxCount(Long.MIN_VALUE, 0);
        MaxCount rest = maximumCount();
        if (value > rest.maximum()) return new MaxCount(value, 1);
        if (value == rest.maximum()) return new MaxCount(value, rest.count() + 1);
        return rest;
    }

    // Задание 17.
    private static long maximumValue() throws IOException {
        long value = readLong();
        if (value == 0) return 0;
        return Math.max(value, maximumValue());
    }

    /** Читает очередное слово побайтно, не создавая общий буферизованный Scanner. */
    private static String readToken() throws IOException {
        StringBuilder token = new StringBuilder();
        int c;
        do {
            c = System.in.read();
        } while (c != -1 && Character.isWhitespace(c));
        while (c != -1 && !Character.isWhitespace(c)) {
            token.append((char) c);
            c = System.in.read();
        }
        if (token.length() == 0) throw new IOException("Не хватает входных данных.");
        return token.toString();
    }

    private static long readLong() throws IOException {
        return Long.parseLong(readToken());
    }
}
