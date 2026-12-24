/**
 * Задание 1. Кот: бежит до 200 м., плавать не умеет, ест из миски.
 */
public class Cat extends Animal {
    private static final int MAX_RUN_DISTANCE = 200;
    private static final int MAX_SWIM_DISTANCE = 0;

    private static int count = 0;

    private final int appetite;
    // При создании кот голоден
    private boolean full = false;

    public Cat(String name, int appetite) {
        super(name, MAX_RUN_DISTANCE, MAX_SWIM_DISTANCE);
        this.appetite = appetite;
        count++;
    }

    @Override
    public void swim(int distance) {
        System.out.println(name + " не умеет плавать");
    }

    // Кот ест, только если в миске хватает еды, иначе не трогает ее
    public void eat(Bowl bowl) {
        if (bowl.takeFood(appetite)) {
            full = true;
            System.out.println(name + " съел " + appetite + " еды");
        } else {
            System.out.println(name + " не стал есть: нужно " + appetite
                    + ", в миске " + bowl.getFood());
        }
    }

    public boolean isFull() {
        return full;
    }

    public void printFullness() {
        System.out.println(name + ": " + (full ? "сыт" : "голоден"));
    }

    // Количество созданных котов
    public static int getCount() {
        return count;
    }
}
