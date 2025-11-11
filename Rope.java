package KI302.Chuchvara.Lab2;

/**
 * Клас, що представляє альпіністську мотузку.
 * Зберігає інформацію про її довжину, діаметр та тип.
 *
 * @author Михайло Чучвара
 * @version 1.0
 */
public class Rope {
    private double length; // Довжина в метрах
    private double diameter; // Діаметр в міліметрах
    private String type; // Тип (наприклад, "динамічна", "статична")

    /**
     * Конструктор за замовчуванням.
     * Ініціалізує мотузку стандартними значеннями.
     */
    public Rope() {
        this.length = 60.0;
        this.diameter = 9.8;
        this.type = "динамічна";
    }

    /**
     * Параметризований конструктор.
     * @param length Довжина мотузки в метрах.
     * @param diameter Діаметр мотузки в міліметрах.
     * @param type Тип мотузки.
     */
    public Rope(double length, double diameter, String type) {
        this.length = length;
        this.diameter = diameter;
        this.type = type;
    }

    /**
     * Повертає рядкове представлення об'єкта Rope.
     * @return Рядок з детальною інформацією про мотузку.
     */
    @Override
    public String toString() {
        return "Мотузка -> Довжина: " + length + "м, Діаметр: " + diameter + "мм, Тип: " + type;
    }

    // Getters
    public double getLength() { return length; }
    public String getType() { return type; }
}