import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        final int ARRAY_SIZE = 20;
        final int MAX_VALUE = 100;

        int[] numbers = new int[ARRAY_SIZE];
        Random random = new Random();
        for (int i = 0; i < ARRAY_SIZE; i++) {

            numbers[i] = random.nextInt(2 * MAX_VALUE + 1) - MAX_VALUE;
        }

        System.out.print("Сгенерированный массив чисел: " + Arrays.toString(numbers));
        System.out.println("\n---");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите целое число для поиска в массиве: ");
        int userNumber;
        try {
            userNumber = scanner.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Ошибка ввода. Используем 0 как значение по умолчанию.");
            userNumber = 0;
            scanner.next();
        } finally {
            scanner.close();
        }
        System.out.println("Число, введенное пользователем: " + userNumber);
        System.out.println("---");


        // Преобразуем массив в IntStream

        //Количество четных чисел
        long evenCount = Arrays.stream(numbers)
                .filter(n -> n % 2 == 0)
                .count();

        //Количество нечетных чисел
        long oddCount = Arrays.stream(numbers)
                .filter(n -> n % 2 != 0)
                .count();

        // Количество чисел, равных 0
        long zeroCount = Arrays.stream(numbers)
                .filter(n -> n == 0)
                .count();

        //Количество чисел, равных введенному значению
        final int finalUserNumber = userNumber;
        long userValueCount = Arrays.stream(numbers)
                .filter(n -> n == finalUserNumber)
                .count();


        // 4. Вывод результатов

        System.out.println("### Результаты подсчета (через Streams) ###");
        System.out.println("1. Количество четных чисел: " + evenCount);
        System.out.println("2. Количество нечетных чисел: " + oddCount);
        System.out.println("3. Количество чисел, равных 0: " + zeroCount);
        System.out.println("4. Количество чисел, равных " + userNumber + ": " + userValueCount);
    }
}
