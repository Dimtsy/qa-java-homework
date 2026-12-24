/**
 * Домашнее задание к Лекции 2.3. Парадигма ООП.
 */
public class Tsybulski_Lesson_3 {

    public static void main(String[] args) {
        // Задание 2. Массив из 5 товаров
        Product[] productsArray = new Product[5];
        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("Ноутбук Office 15", "15.03.2025",
                "TechLine", "China", 3200, false);
        productsArray[2] = new Product("Наушники Sound Pro", "20.05.2025",
                "AudioLab", "Vietnam", 450.5, true);
        productsArray[3] = new Product("Кофемашина Aroma", "11.01.2025",
                "HomeTech", "Italy", 1890, false);
        productsArray[4] = new Product("Монитор View 27", "07.04.2025",
                "ViewMax", "Poland", 999.99, false);

        System.out.println("=== Товары ===");
        for (Product product : productsArray) {
            product.printInfo();
            System.out.println();
        }

        // Задание 3. Объекты внутреннего класса создаются через объект Park
        Park park = new Park("Центральный парк");
        Park.Attraction[] attractions = {
                park.new Attraction("Колесо обозрения", "10:00 - 22:00", 15),
                park.new Attraction("Американские горки", "12:00 - 21:00", 25.5),
                park.new Attraction("Карусель", "10:00 - 20:00", 8)
        };

        System.out.println("=== Аттракционы ===");
        for (Park.Attraction attraction : attractions) {
            attraction.printInfo();
            System.out.println();
        }
    }
}
