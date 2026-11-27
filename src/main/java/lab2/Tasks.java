package lab2;

import java.math.BigInteger;
import java.util.Map;

public class Tasks {

    // Задание 1. Возведение в степень
    public static double pow(double x, int n) {
        if (n < 0) {
            throw new IllegalArgumentException();
        }

        double result = 1;

        for (int i = 0; i < n; i++) {
            result *= x;
        }

        return result;
    }

    // Задание 2. Нахождение НОД
    public static int gcd(int a, int b) {
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }

        return a;
    }

    // Задание 3. Наименьшая цифра
    public static int minDigit(int x) {
        int min = x % 10;

        while (x > 0) {
            int digit = x % 10;

            if (digit < min) {
                min = digit;
            }

            x /= 10;
        }

        return min;
    }

    // Задание 4. Числа Фибоначчи
    public static BigInteger fibb(int n) {
        if (n < 0 || n > 1000) {
            throw new IllegalArgumentException();
        }

        BigInteger a = BigInteger.ZERO;
        BigInteger b = BigInteger.ONE;

        for (int i = 0; i < n; i++) {
            BigInteger sum = a.add(b);
            a = b;
            b = sum;
        }

        return a;
    }

    // Задание 5. Множественное число
    public static String pluralizeRecords(int n) {
        int last = n % 10;
        int lastTwo = n % 100;

        String start = "В результате выполнения запроса ";

        if (last == 1 && lastTwo != 11) {
            return start + "была найдена " + n + " запись";
        }

        if (last >= 2 && last <= 4 &&
                (lastTwo < 12 || lastTwo > 14)) {
            return start + "были найдены " + n + " записи";
        }

        return start + "было найдено " + n + " записей";
    }

    // Задание 6. Сортировка объектов
    public static Map<?, ?>[] getSortedArray(
            Map<?, ?>[] array, String key) {

        Map<?, ?>[] result = new Map<?, ?>[array.length];

        for (int i = 0; i < array.length; i++) {
            result[i] = array[i];
        }

        for (int i = 0; i < result.length - 1; i++) {
            for (int j = 0; j < result.length - i - 1; j++) {

                Object a = result[j].get(key);
                Object b = result[j + 1].get(key);

                boolean swap;

                if (a instanceof Number && b instanceof Number) {
                    swap = ((Number) a).doubleValue() >
                           ((Number) b).doubleValue();
                } else {
                    swap = greater((String) a, (String) b);
                }

                if (swap) {
                    Map<?, ?> temp = result[j];
                    result[j] = result[j + 1];
                    result[j + 1] = temp;
                }
            }
        }

        return result;
    }

    // Сравнение строк посимвольно
    private static boolean greater(String a, String b) {
        int i = 0;

        while (i < a.length() && i < b.length()) {
            if (a.charAt(i) != b.charAt(i)) {
                return a.charAt(i) > b.charAt(i);
            }
            i++;
        }

        return a.length() > b.length();
    }

    // Задание 7. Шифр Цезаря
    public static String cesar(String str, int shift,
                               String action) {

        String lower = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
        String upper = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ";

        shift %= 33;

        if (action.equals("decode")) {
            shift = -shift;
        } else if (!action.equals("encode")) {
            throw new IllegalArgumentException();
        }

        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            int index = lower.indexOf(c);
            String alphabet = lower;

            if (index == -1) {
                index = upper.indexOf(c);
                alphabet = upper;
            }

            if (index == -1) {
                result += c;
            } else {
                int newIndex = (index + shift + 33) % 33;
                result += alphabet.charAt(newIndex);
            }
        }

        return result;
    }

    // Расшифровка "эзтыхз фзъзъз":
    // "хакуна матата", сдвиг 8.

    // Задание 8. Проверка простого числа
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }

        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }
}
