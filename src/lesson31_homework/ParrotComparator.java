package lesson31_homework;

import java.util.Comparator;

public class ParrotComparator implements Comparator<Parrot> {

    /**
     * Реализация интерфейса Comparator для сортировки по количеству слов.
     * Возвращает:
     * - отрицательное число, если у попугая 'p1' меньше слов, чем у 'p2'
     * - 0, если количество слов одинаково
     * - положительное число, если у попугая 'p1' больше слов, чем у 'p2'
     */
    @Override
    public int compare(Parrot p1, Parrot p2) {
        return p1.getWordCount() - p2.getWordCount();
    }
}