import java.io.IOException;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

/** Рекурсивные задачи из практической работы № 8. Запуск: java RecursionTasks <номер 1-17>. */
public class RecursionTasks {
    private record MaxCount(long maximum, long count) {}

    private static long sumDigits(long n) {
        if (n == Long.MIN_VALUE) {
            long sum = 0;
            for (char c : BigInteger.valueOf(n).abs().toString().toCharArray())
                sum += c - '0';
            return sum;
        }
        n = Math.abs(n);
        if (n < 10) return n;
        return n % 10 + sumDigits(n / 10);
    }
    private static long readLong() throws IOException {
        java.io.BufferedReader br = new java.io.BufferedReader(
            new java.io.InputStreamReader(System.in));
        return Long.parseLong(br.readLine().trim());
    }
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.out.println("Запуск: java RecursionTasks <номер задания 1-17>");
            return;
        }
        int task = Integer.parseInt(args[0]);
        System.out.println(sumDigits(readLong()));
    }
}
