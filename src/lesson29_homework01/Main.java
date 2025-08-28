package lesson29_homework01;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Создаем список и инициализируем его значениями
        List<Integer> numbers = new ArrayList<>(Arrays.asList(4, 8, 7, 10, 2, 9, 11, 5, 8, 0, 5));

        // Выводим исходный список
        System.out.println("Исходный список: " + numbers);

        // Удаляем числа, которые делятся на 5
        numbers.removeIf(number -> number % 5 == 0);

        // Выводим измененный список
        System.out.println("Список после удаления чисел, кратных 5: " + numbers);
    }
}
