package lesson27_homework;

public class MultiplicationTable {

    public static void main(String[] args) {

        // 1. Создание двумерного массива 10x10
        int[][] multiplicationTable = new int[10][10];

        // 2. Заполнение массива в цикле
        // Внешний цикл для строк
        for (int i = 0; i < 10; i++) {
            // Внутренний цикл для столбцов
            for (int j = 0; j < 10; j++) {
                multiplicationTable[i][j] = i * j;
            }
        }

        // 3. Вывод таблицы умножения в консоль
        // Внешний цикл для строк
        for (int i = 0; i < 10; i++) {
            // Внутренний цикл для столбцов
            for (int j = 0; j < 10; j++) {
                System.out.print(multiplicationTable[i][j] + "\t"); // \t добавляет табуляцию для ровного вывода
            }
            System.out.println(); // Переход на новую строку после каждого ряда
        }
    }
}
