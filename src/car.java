import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.text.NumberFormat;
import java.util.Locale;

class Car {
    private String name;
    private int productionYear;
    private double price; // В рублях (RUB)
    private Color color;
    private double engineVolume; // Объем двигателя

    // Конструктор
    public Car(String name, int productionYear, double price, Color color, double engineVolume) {
        this.name = name;
        this.productionYear = productionYear;
        this.price = price;
        this.color = color;
        this.engineVolume = engineVolume;
    }

    // Геттеры
    public String getName() {
        return name;
    }

    public int getProductionYear() {
        return productionYear;
    }

    public double getPrice() {
        return price;
    }

    public Color getColor() {
        return color;
    }

    public double getEngineVolume() {
        return engineVolume;
    }

    // Метод toString для удобного вывода информации
    @Override
    public String toString() {
        NumberFormat rubFormat = NumberFormat.getCurrencyInstance(new Locale("ru", "RU"));
        String formattedPrice = rubFormat.format(price);

        String colorName;
        if (color.equals(Color.RED)) colorName = "Красный";
        else if (color.equals(Color.BLUE)) colorName = "Синий";
        else if (color.equals(Color.BLACK)) colorName = "Черный";
        else if (color.equals(Color.WHITE)) colorName = "Белый";
        else if (color.equals(Color.GRAY)) colorName = "Серый";
        else colorName = "Другой цвет";

        return String.format(
                "Name: %-15s | Year: %4d | Price: %-13s | Color: %-8s | Engine Volume: %.1f л",
                name, productionYear, formattedPrice, colorName, engineVolume
        );
    }
}

class CarCatalog {

    private static final Color TARGET_COLOR = Color.BLUE;
    private static final double MINIMUM_PRICE = 2_500_000.0;
    private static final int MIN_YEAR = 2018;
    private static final int MAX_YEAR = 2022;

    private static final Random RANDOM = new Random();

    private static List<Car> generateCars(int count) {
        List<Car> cars = new ArrayList<>();
        String[] names = {"Toyota", "BMW", "Lada", "Mercedes", "Kia", "Ford"};
        Color[] colors = {Color.RED, Color.BLUE, Color.BLACK, Color.WHITE, Color.GRAY};

        for (int i = 0; i < count; i++) {
            String name = names[RANDOM.nextInt(names.length)];
            int year = 2015 + RANDOM.nextInt(10);
            // Цена от 800 000 до 5 000 000 с шагом 50 000 RUB
            double price = 800_000.0 + (RANDOM.nextInt(85) * 50_000.0);
            Color color = colors[RANDOM.nextInt(colors.length)];
            // Объем двигателя от 1.6 до 3.0 л
            double engineVolume = 1.6 + RANDOM.nextInt(15) / 10.0;
            engineVolume = Math.round(engineVolume * 10.0) / 10.0;

            cars.add(new Car(name, year, price, color, engineVolume));
        }
        return cars;
    }

    public static void showAllCars(List<Car> catalog) {
        System.out.println("--- 1. Показать все автомобили (Всего: " + catalog.size() + ") ---");
        catalog.forEach(System.out::println);
        System.out.println("--------------------------------------------------\n");
    }

    public static void showCarsByColor(List<Car> catalog, Color targetColor) {
        String colorName = "Синий";
        System.out.println("--- 2. Показать все автомобили заданного цвета (" + colorName + ") ---");
        List<Car> filtered = catalog.stream()
                .filter(car -> car.getColor().equals(targetColor))
                .toList();

        if (filtered.isEmpty()) {
            System.out.println("Нет автомобилей заданного цвета.");
        } else {
            filtered.forEach(System.out::println);
        }
        System.out.println("--------------------------------------------------\n");
    }

    public static void showCarsAbovePrice(List<Car> catalog, double minPrice) {
        NumberFormat rubFormat = NumberFormat.getCurrencyInstance(new Locale("ru", "RU"));
        String formattedMinPrice = rubFormat.format(minPrice);
        System.out.printf("--- 3. Показать все автомобили дороже %s ---\n", formattedMinPrice);

        List<Car> filtered = catalog.stream()
                .filter(car -> car.getPrice() > minPrice)
                .toList();

        if (filtered.isEmpty()) {
            System.out.println("Нет автомобилей дороже заданной цены.");
        } else {
            filtered.forEach(System.out::println);
        }
        System.out.println("--------------------------------------------------\n");
    }

    public static void showCarsByYearRange(List<Car> catalog, int minYear, int maxYear) {
        System.out.printf("--- 4. Показать все автомобили в диапазоне годов: [%d - %d] ---\n", minYear, maxYear);
        List<Car> filtered = catalog.stream()
                .filter(car -> car.getProductionYear() >= minYear && car.getProductionYear() <= maxYear)
                .toList();

        if (filtered.isEmpty()) {
            System.out.println("Нет автомобилей в заданном диапазоне годов.");
        } else {
            filtered.forEach(System.out::println);
        }
        System.out.println("--------------------------------------------------\n");
    }

    public static void main(String[] args) {
        List<Car> carCatalog = generateCars(20);
        showAllCars(carCatalog);
        showCarsByColor(carCatalog, TARGET_COLOR);
        showCarsAbovePrice(carCatalog, MINIMUM_PRICE);
        showCarsByYearRange(carCatalog, MIN_YEAR, MAX_YEAR);
    }
}
