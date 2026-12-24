import java.util.Arrays;

/**
 * Домашнее задание к Лекции 2.2.
 * Введение в Java, строки, операторы, циклы, массивы, методы.
 */
public class Tsybulski_Lesson_2 {

    public static void main(String[] args) {
        System.out.println("Задание 1");
        printThreeWords();

        System.out.println("\nЗадание 2");
        checkSumSign();

        System.out.println("\nЗадание 3");
        printColor();

        System.out.println("\nЗадание 4");
        compareNumbers();

        System.out.println("\nЗадание 5");
        System.out.println("4 + 5: " + isSumBetween10And20(4, 5));
        System.out.println("5 + 5: " + isSumBetween10And20(5, 5));
        System.out.println("10 + 10: " + isSumBetween10And20(10, 10));
        System.out.println("10 + 11: " + isSumBetween10And20(10, 11));

        System.out.println("\nЗадание 6");
        printNumberSign(-1);
        printNumberSign(0);
        printNumberSign(1);

        System.out.println("\nЗадание 7");
        System.out.println("-1: " + isNegative(-1));
        System.out.println("0: " + isNegative(0));
        System.out.println("1: " + isNegative(1));

        System.out.println("\nЗадание 8");
        printStringSeveralTimes("Hello, Java!", 3);

        System.out.println("\nЗадание 9");
        System.out.println("2023: " + isLeapYear(2023));
        System.out.println("2024: " + isLeapYear(2024));
        System.out.println("1900: " + isLeapYear(1900));
        System.out.println("2000: " + isLeapYear(2000));

        System.out.println("\nЗадание 10");
        invertArray();

        System.out.println("\nЗадание 11");
        fillArrayTo100();

        System.out.println("\nЗадание 12");
        doubleNumbersLessThan6();

        System.out.println("\nЗадание 13");
        fillDiagonals();

        System.out.println("\nЗадание 14");
        System.out.println(Arrays.toString(createArray(5, 7)));
    }

    // 1. Печатает в столбец три слова
    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    // 2. Определяет знак суммы двух чисел
    public static void checkSumSign() {
        int a = 7;
        int b = -10;
        if (a + b >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    // 3. Печатает цвет в зависимости от значения
    public static void printColor() {
        int value = 100;
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value <= 100) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
    }

    // 4. Сравнивает два числа
    public static void compareNumbers() {
        int a = 5;
        int b = 8;
        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    // 5. Проверяет, что сумма лежит в пределах от 10 до 20 (включительно)
    public static boolean isSumBetween10And20(int a, int b) {
        // long, чтобы сумма больших чисел не вышла за границы int
        long sum = (long) a + b;
        return sum >= 10 && sum <= 20;
    }

    // 6. Печатает, положительное число или отрицательное (ноль - положительное)
    public static void printNumberSign(int number) {
        if (number >= 0) {
            System.out.println(number + " - положительное число");
        } else {
            System.out.println(number + " - отрицательное число");
        }
    }

    // 7. Возвращает true, если число отрицательное (ноль - положительное)
    public static boolean isNegative(int number) {
        return number < 0;
    }

    // 8. Печатает строку указанное количество раз
    public static void printStringSeveralTimes(String text, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println(text);
        }
    }

    // 9. Високосный год: каждый 4-й, кроме каждого 100-го, при этом каждый 400-й - високосный
    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

    // 10. Заменяет в массиве 0 на 1 и 1 на 0
    public static void invertArray() {
        int[] numbers = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        System.out.println("До:    " + Arrays.toString(numbers));
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == 0) {
                numbers[i] = 1;
            } else {
                numbers[i] = 0;
            }
        }
        System.out.println("После: " + Arrays.toString(numbers));
    }

    // 11. Заполняет массив длиной 100 значениями от 1 до 100
    public static void fillArrayTo100() {
        int[] numbers = new int[100];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = i + 1;
        }
        System.out.println(Arrays.toString(numbers));
    }

    // 12. Умножает на 2 числа меньше 6
    public static void doubleNumbersLessThan6() {
        int[] numbers = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        System.out.println("До:    " + Arrays.toString(numbers));
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < 6) {
                numbers[i] *= 2;
            }
        }
        System.out.println("После: " + Arrays.toString(numbers));
    }

    // 13. Заполняет единицами обе диагонали квадратного массива
    public static void fillDiagonals() {
        int size = 5;
        int[][] table = new int[size][size];
        for (int i = 0; i < size; i++) {
            table[i][i] = 1;
            table[i][size - 1 - i] = 1;
        }
        for (int[] row : table) {
            System.out.println(Arrays.toString(row));
        }
    }

    // 14. Возвращает массив длиной len, каждая ячейка которого равна initialValue
    public static int[] createArray(int len, int initialValue) {
        int[] numbers = new int[len];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = initialValue;
        }
        return numbers;
    }
}
