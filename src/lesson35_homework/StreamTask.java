package lesson35_homework;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class StreamTask {

    public static void main(String[] args) {
        // Создаем объект Random для генерации случайных чисел.
        Random random = new Random();

        // Создаем исходный список и заполняем его 10 случайными числами от 0 до 20.
        // Используем Stream.generate для создания бесконечного потока,
        // limit(10) ограничивает его 10 элементами.
        // map(r -> random.nextInt(21)) генерирует случайное число от 0 до 20.
        // collect(Collectors.toList()) собирает элементы в новый список.
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            numbers.add(random.nextInt(21)); // Генерируем числа от 0 до 20
        }
        System.out.println("Исходный список: " + numbers);
    }
}
