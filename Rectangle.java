/**
 * Задание 2. Прямоугольник.
 */
public class Rectangle implements Polygon {
    private final double width;
    private final double height;
    private final String fillColor;
    private final String borderColor;

    public Rectangle(double width, double height, String fillColor, String borderColor) {
        this.width = width;
        this.height = height;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override
    public String getName() {
        return "Прямоугольник";
    }

    @Override
    public String getFillColor() {
        return fillColor;
    }

    @Override
    public String getBorderColor() {
        return borderColor;
    }

    @Override
    public double[] getSides() {
        return new double[]{width, height, width, height};
    }

    @Override
    public double calculateArea() {
        return width * height;
    }
}
