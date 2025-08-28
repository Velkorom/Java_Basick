package lesson31_homework;

import java.util.Comparator;
import java.util.Objects;

public class Parrot implements Comparable<Parrot> {

    // Приватные поля для хранения возраста и количества слов
    private int age;
    private int wordCount;

    // Конструктор для инициализации объекта Parrot
    public Parrot(int age, int wordCount) {
        this.age = age;
        this.wordCount = wordCount;
    }

    // Геттеры для доступа к полям
    public int getAge() {
        return age;
    }

    public int getWordCount() {
        return wordCount;
    }

    /**
     * Реализация интерфейса Comparable для сортировки по возрасту.
     * Возвращает:
     * - отрицательное число, если текущий попугай моложе другого
     * - 0, если возраст одинаковый
     * - положительное число, если текущий попугай старше другого
     */
    @Override
    public int compareTo(Parrot otherParrot) {
        return this.age - otherParrot.age;
    }

    // Переопределение метода toString для удобного вывода в консоль
    @Override
    public String toString() {
        return "Parrot{" +
                "age=" + age +
                ", wordCount=" + wordCount +
                '}';
    }

    // Переопределение методов equals и hashCode для корректной работы в коллекциях
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Parrot parrot = (Parrot) o;
        return age == parrot.age && wordCount == parrot.wordCount;
    }

    @Override
    public int hashCode() {
        return Objects.hash(age, wordCount);
    }
}

