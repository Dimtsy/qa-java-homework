/**
 * Задание 1. Миска с едой. Количество еды не может стать отрицательным.
 */
public class Bowl {
    private int food;

    public Bowl(int food) {
        // Отрицательное начальное количество заменяем на 0
        this.food = Math.max(food, 0);
    }

    // Забирает еду из миски. Если еды не хватает, миска не меняется
    public boolean takeFood(int amount) {
        if (amount < 0 || amount > food) {
            return false;
        }
        food -= amount;
        return true;
    }

    // Добавляет еду в миску
    public void addFood(int amount) {
        if (amount <= 0) {
            System.out.println("Добавить можно только положительное количество еды");
            return;
        }
        food += amount;
        System.out.println("В миску добавили " + amount + " еды, стало " + food);
    }

    public int getFood() {
        return food;
    }
}
