/**
 * Задание 3. Класс "Парк" с внутренним классом "Аттракцион".
 */
public class Park {
    private final String name;

    public Park(String name) {
        this.name = name;
    }

    // Внутренний класс: каждый аттракцион принадлежит конкретному парку
    public class Attraction {
        private final String title;
        private final String workingHours;
        private final double price;

        public Attraction(String title, String workingHours, double price) {
            this.title = title;
            this.workingHours = workingHours;
            this.price = price;
        }

        // Выводит информацию об аттракционе в консоль
        public void printInfo() {
            // name - поле внешнего класса Park
            System.out.println("Парк: " + name);
            System.out.println("Аттракцион: " + title);
            System.out.println("Время работы: " + workingHours);
            System.out.println("Стоимость: " + price);
        }
    }
}
