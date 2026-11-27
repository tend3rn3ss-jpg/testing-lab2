package lab2;

import java.math.BigInteger;
import java.util.Map;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class TasksTest {

    // Задание 1. Возведение в степень
    @ParameterizedTest
    @CsvSource({
        "2, 3, 8",
        "5, 1, 5",
        "7, 0, 1",
        "0, 5, 0",
        "-2, 3, -8",
        "-2, 4, 16",
        "1.5, 2, 2.25"
    })
    void testPow(double x, int n, double expected) {
        assertEquals(expected, Tasks.pow(x, n), 0.000001);
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, -5})
    void testInvalidPower(int n) {
        assertThrows(IllegalArgumentException.class,
                () -> Tasks.pow(2, n));
    }

    // Задание 2. Нахождение НОД
    @ParameterizedTest
    @CsvSource({
        "48, 18, 6",
        "18, 48, 6",
        "12, 12, 12",
        "7, 13, 1",
        "0, 5, 5",
        "5, 0, 5",
        "0, 0, 0"
    })
    void testGcd(int a, int b, int expected) {
        assertEquals(expected, Tasks.gcd(a, b));
    }

    // Задание 3. Наименьшая цифра
    @ParameterizedTest
    @CsvSource({
        "58321, 1",
        "902, 0",
        "7, 7",
        "0, 0",
        "999, 9",
        "12345, 1",
        "54321, 1"
    })
    void testMinDigit(int x, int expected) {
        assertEquals(expected, Tasks.minDigit(x));
    }

    // Задание 4. Числа Фибоначчи
    @ParameterizedTest
    @CsvSource({
        "0, 0",
        "1, 1",
        "2, 1",
        "5, 5",
        "10, 55",
        "20, 6765",
        "50, 12586269025",
        "1000, 43466557686937456435688527675040625802564660517371780402481729089536555417949051890403879840079255169295922593080322634775209689623239873322471161642996440906533187938298969649928516003704476137795166849228875"
    })
    void testFibb(int n, String expected) {
        assertEquals(new BigInteger(expected), Tasks.fibb(n));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 1001})
    void testInvalidFibb(int n) {
        assertThrows(IllegalArgumentException.class,
                () -> Tasks.fibb(n));
    }

    // Задание 5. Множественное число
    @ParameterizedTest
    @CsvSource({
        "0, было найдено 0 записей",
        "1, была найдена 1 запись",
        "2, были найдены 2 записи",
        "3, были найдены 3 записи",
        "4, были найдены 4 записи",
        "5, было найдено 5 записей",
        "10, было найдено 10 записей",
        "11, было найдено 11 записей",
        "12, было найдено 12 записей",
        "13, было найдено 13 записей",
        "14, было найдено 14 записей",
        "21, была найдена 21 запись",
        "22, были найдены 22 записи",
        "25, было найдено 25 записей",
        "101, была найдена 101 запись",
        "111, было найдено 111 записей"
    })
    void testPluralizeRecords(int n, String expected) {
        assertEquals(
            "В результате выполнения запроса " + expected,
            Tasks.pluralizeRecords(n)
        );
    }

    // Задание 6. Сортировка объектов
    static Stream<Arguments> sortingData() {

        Map<String, Object> a = Map.of(
                "name", "Анна", "age", 25);
        Map<String, Object> b = Map.of(
                "name", "Иван", "age", 19);
        Map<String, Object> c = Map.of(
                "name", "Борис", "age", 21);
        Map<String, Object> d = Map.of(
                "name", "Олег", "age", 19);

        return Stream.of(
            Arguments.of(
                new Map[]{a, b, c}, "age",
                new Map[]{b, c, a}),

            Arguments.of(
                new Map[]{a, b, c}, "name",
                new Map[]{a, c, b}),

            Arguments.of(
                new Map[]{b, c, a}, "age",
                new Map[]{b, c, a}),

            Arguments.of(
                new Map[]{a, c, b}, "age",
                new Map[]{b, c, a}),

            Arguments.of(
                new Map[]{a, b, d}, "age",
                new Map[]{b, d, a}),

            Arguments.of(
                new Map[]{a}, "age",
                new Map[]{a}),

            Arguments.of(
                new Map[]{}, "age",
                new Map[]{})
        );
    }

    @ParameterizedTest
    @MethodSource("sortingData")
    void testSorting(Map<?, ?>[] array, String key,
                     Map<?, ?>[] expected) {

        Map<?, ?>[] original = array.clone();

        assertArrayEquals(expected,
                Tasks.getSortedArray(array, key));

        assertArrayEquals(original, array);
    }

    // Задание 7. Шифр Цезаря
    @ParameterizedTest
    @CsvSource({
        "абв, 1, encode, бвг",
        "бвг, 1, decode, абв",
        "Яя, 1, encode, Аа",
        "ё, 1, encode, ж",
        "ж, 1, decode, ё",
        "привет, 0, encode, привет",
        "привет, 33, encode, привет",
        "абв, 34, encode, бвг",
        "абв, -1, encode, яаб",
        "123!?, 5, encode, 123!?",
        "'', 3, encode, ''",
        "эзтыхз фзъзъз, 8, decode, хакуна матата",
        "хакуна матата, 8, encode, эзтыхз фзъзъз"
    })
    void testCesar(String str, int shift,
                   String action, String expected) {
        assertEquals(expected,
                Tasks.cesar(str, shift, action));
    }

    @ParameterizedTest
    @ValueSource(strings = {"test", "wrong"})
    void testInvalidAction(String action) {
        assertThrows(IllegalArgumentException.class,
                () -> Tasks.cesar("привет", 1, action));
    }

    // Задание 8. Проверка простого числа
    @ParameterizedTest
    @CsvSource({
        "-5, false",
        "0, false",
        "1, false",
        "2, true",
        "3, true",
        "4, false",
        "7, true",
        "9, false",
        "17, true",
        "25, false",
        "97, true",
        "100, false"
    })
    void testIsPrime(int n, boolean expected) {
        assertEquals(expected, Tasks.isPrime(n));
    }
}
