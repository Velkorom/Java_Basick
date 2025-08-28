package lesson31_homework;

import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        // Создаем несколько объектов Parrot
        Parrot parrot1 = new Parrot(5, 50);
        Parrot parrot2 = new Parrot(3, 150);
        Parrot parrot3 = new Parrot(8, 20);
        Parrot parrot4 = new Parrot(3, 100);

        // --- Часть 1: Сортировка по возрасту ---
        System.out.println("Сортировка по возрасту (используется Comparable):");

        // TreeSet по умолчанию использует compareTo() из класса Parrot для сортировки.
        // Ожидаемый результат: попугаи отсортированы по возрастанию возраста.
        TreeSet<Parrot> parrotsByAge = new TreeSet<>();
        parrotsByAge.add(parrot1);
        parrotsByAge.add(parrot2);
        parrotsByAge.add(parrot3);
        parrotsByAge.add(parrot4);

        // Выводим отсортированную коллекцию
        System.out.println(parrotsByAge);

        System.out.println("--------------------------------------------------");

        // --- Часть 2: Сортировка по количеству слов ---
        System.out.println("Сортировка по количеству слов (используется Comparator):");

        // Создаем экземпляр нашего компаратора
        ParrotComparator wordCountComparator = new ParrotComparator();

        // TreeSet принимает компаратор в конструкторе для определения порядка сортировки.
        // Ожидаемый результат: попугаи отсортированы по возрастанию количества слов.
        TreeSet<Parrot> parrotsByWords = new TreeSet<>(wordCountComparator);
        parrotsByWords.add(parrot1);
        parrotsByWords.add(parrot2);
        parrotsByWords.add(parrot3);
        parrotsByWords.add(parrot4);

        // Выводим отсортированную коллекцию
        System.out.println(parrotsByWords);
    }
}
