/**
 * Домашнее задание к Лекции 2.4. Принципы ООП.
 */
public class Tsybulski_Lesson_4 {

    public static void main(String[] args) {
        System.out.println("=== Задание 1. Животные ===");
        runAnimalsTask();

        System.out.println("\n=== Задание 2. Фигуры ===");
        runShapesTask();
    }

    private static void runAnimalsTask() {
        Dog dogBobik = new Dog("Бобик");
        Dog dogSharik = new Dog("Шарик");
        Cat[] cats = {
                new Cat("Барсик", 10),
                new Cat("Мурзик", 15),
                new Cat("Рыжик", 5)
        };

        // Бег и плавание, в том числе на границах ограничений
        dogBobik.run(150);
        dogBobik.run(500);
        dogBobik.run(501);
        dogSharik.swim(10);
        dogSharik.swim(11);
        cats[0].run(200);
        cats[0].run(201);
        cats[0].swim(5);

        System.out.println("\nСоздано котов: " + Cat.getCount());
        System.out.println("Создано собак: " + Dog.getCount());
        System.out.println("Создано животных: " + Animal.getCount());

        // Еды хватит не всем котам
        Bowl bowl = new Bowl(20);
        System.out.println("\nВ миске " + bowl.getFood() + " еды");
        for (Cat cat : cats) {
            cat.eat(bowl);
        }
        printCatsFullness(cats);

        // Добавляем еду и кормим тех, кто остался голодным
        System.out.println();
        bowl.addFood(20);
        for (Cat cat : cats) {
            if (!cat.isFull()) {
                cat.eat(bowl);
            }
        }
        printCatsFullness(cats);
        System.out.println("В миске осталось " + bowl.getFood() + " еды");
    }

    private static void printCatsFullness(Cat[] cats) {
        System.out.println("Сытость котов:");
        for (Cat cat : cats) {
            cat.printFullness();
        }
    }

    private static void runShapesTask() {
        Shape[] shapes = {
                new Circle(5, "красный", "черный"),
                new Rectangle(4, 6, "синий", "белый"),
                new Triangle(3, 4, 5, "зеленый", "желтый")
        };
        for (Shape shape : shapes) {
            shape.printInfo();
        }
    }
}
