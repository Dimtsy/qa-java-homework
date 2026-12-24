/**
 * Задание 2. Геометрическая фигура.
 */
public interface Shape {
    String getName();

    String getFillColor();

    String getBorderColor();

    double calculatePerimeter();

    double calculateArea();

    // Общий для всех фигур вывод характеристик
    default void printInfo() {
        System.out.println(getName());
        System.out.println("  Периметр: " + String.format("%.2f", calculatePerimeter()));
        System.out.println("  Площадь: " + String.format("%.2f", calculateArea()));
        System.out.println("  Цвет фона: " + getFillColor());
        System.out.println("  Цвет границ: " + getBorderColor());
    }
}
