/**
 * Задание 1. Базовый класс "Животное".
 */
public abstract class Animal {
    private static int count = 0;

    protected final String name;
    private final int maxRunDistance;
    private final int maxSwimDistance;

    public Animal(String name, int maxRunDistance, int maxSwimDistance) {
        this.name = name;
        this.maxRunDistance = maxRunDistance;
        this.maxSwimDistance = maxSwimDistance;
        count++;
    }

    public void run(int distance) {
        if (distance <= maxRunDistance) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может пробежать " + distance
                    + " м. (максимум " + maxRunDistance + " м.)");
        }
    }

    public void swim(int distance) {
        if (distance <= maxSwimDistance) {
            System.out.println(name + " проплыл " + distance + " м.");
        } else {
            System.out.println(name + " не может проплыть " + distance
                    + " м. (максимум " + maxSwimDistance + " м.)");
        }
    }

    // Количество всех созданных животных
    public static int getCount() {
        return count;
    }
}
