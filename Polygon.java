/**
 * Задание 2. Многоугольник. Периметр считается одинаково для любого многоугольника,
 * поэтому расчет вынесен в дефолтный метод.
 */
public interface Polygon extends Shape {
    double[] getSides();

    @Override
    default double calculatePerimeter() {
        double perimeter = 0;
        for (double side : getSides()) {
            perimeter += side;
        }
        return perimeter;
    }
}
