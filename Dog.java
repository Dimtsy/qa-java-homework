/**
 * Задание 1. Собака: бежит до 500 м., плывет до 10 м.
 */
public class Dog extends Animal {
    private static final int MAX_RUN_DISTANCE = 500;
    private static final int MAX_SWIM_DISTANCE = 10;

    private static int count = 0;

    public Dog(String name) {
        super(name, MAX_RUN_DISTANCE, MAX_SWIM_DISTANCE);
        count++;
    }

    // Количество созданных собак
    public static int getCount() {
        return count;
    }
}
