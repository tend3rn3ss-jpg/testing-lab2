package lab2;

import java.util.Map;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        // Задание 1
        System.out.println("1. Степень: " + Tasks.pow(2, 3));

        // Задание 2
        System.out.println("2. НОД: " + Tasks.gcd(48, 18));

        // Задание 3
        System.out.println("3. Наименьшая цифра: " + Tasks.minDigit(58321));

        // Задание 4
        System.out.println("4. Число Фибоначчи: " + Tasks.fibb(10));

        // Задание 5
        System.out.println("5. " + Tasks.pluralizeRecords(22));

        // Задание 6
        Map<?, ?>[] array = {
            Map.of("name", "Анна", "age", 25),
            Map.of("name", "Иван", "age", 19),
            Map.of("name", "Борис", "age", 21)
        };

        System.out.println("6. Исходный массив:");
        System.out.println(Arrays.toString(array));

        System.out.println("Отсортированный массив:");
        System.out.println(Arrays.toString(
                Tasks.getSortedArray(array, "age")));

        // Задание 7
        System.out.println("7. Расшифровка: " +
                Tasks.cesar("эзтыхз фзъзъз", 8, "decode"));
    }
}
