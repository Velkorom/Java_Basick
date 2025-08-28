package lesson34_homework;

import java.util.function.Function;

public class Main {
    /*
      Основной метод для демонстрации использования функции.
     */
    public static void main(String[] args) {
        // Создаем экземпляр Function.
        // Здесь мы указываем, что функция принимает Integer и возвращает String.
        // (x) -> — это лямбда-выражение. 'x' — это входной параметр (целое число).
        // x * x — вычисление квадрата числа.
        // "Квадрат числа " + x + " равен " + (x * x) — создание итоговой строки.
        Function<Integer, String> squareToString = (x) -> "Квадрат числа " + x + " равен " + (x * x);

        // Используем метод apply() для вычисления результата.
        // apply() — это единственный абстрактный метод в интерфейсе Function.
        // Он выполняет логику, определенную в лямбда-выражении.
        String result1 = squareToString.apply(5);
        System.out.println(result1); // Выведет: Квадрат числа 5 равен 25

        String result2 = squareToString.apply(10);
        System.out.println(result2); // Выведет: Квадрат числа 10 равен 100

        String result3 = squareToString.apply(-3);
        System.out.println(result3); // Выведет: Квадрат числа -3 равен 9
    }
}
