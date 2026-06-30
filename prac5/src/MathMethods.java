public class MathMethods {
    public static void main(String[] args) {
        // 5. Вызов всех методов из main() и демонстрация их работы
        
        System.out.println("--- Проверка методов sum ---");
        int sumOfTwo = sum(15, 27);
        System.out.println("Сумма двух чисел (15 + 27): " + sumOfTwo);

        int sumOfThree = sum(10, 20, 30);
        System.out.println("Сумма трёх чисел (10 + 20 + 30): " + sumOfThree);

        System.out.println("\n--- Проверка метода isEven ---");
        int firstNumber = 42;
        int secondNumber = 7;
        System.out.println("Число " + firstNumber + " чётное? -> " + isEven(firstNumber));
        System.out.println("Число " + secondNumber + " чётное? -> " + isEven(secondNumber));

        System.out.println("\n--- Проверка метода printMessage ---");
        printMessage("Все математические методы успешно отработали!");
    }

    // 1. Метод sum(int a, int b), возвращающий сумму двух чисел
    public static int sum(int a, int b) {
        return a + b;
    }

    // 2. Перегруженный метод sum(int a, int b, int c)
    public static int sum(int a, int b, int c) {
        return a + b + c;
    }

    // 3. Метод isEven(int number), возвращающий true, если число чётное
    public static boolean isEven(int number) {
        // Оператор % возвращает остаток от деления. Если остаток от деления на 2 равен 0, то число чётное.
        return number % 2 == 0;
    }

    // 4. Метод printMessage(String message), который просто выводит сообщение на экран
    public static void printMessage(String message) {
        System.out.println(">> " + message);
    }
}