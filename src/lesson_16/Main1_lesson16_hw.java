package lesson_16;

import java.util.Scanner;

public class Main1_lesson16_hw {
    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

         // Запрос количество рядов
        System.out.print("Введите количество рядов: ");
        int numR = scanner.nextInt();// Считываем целое число

        //Запрос количества сидений в каждом ряду
        System.out.print("Введите количества сидений в каждом ряду: ");
        int seatsPerR = scanner.nextInt(); // Считываем целое число

        // Запрос количество пассажиров
        System.out.print("Введите количество пассажиров: ");
        int passenBook = scanner.nextInt();

        // Вычисление общего количества мест
        int totalSeats = numR * seatsPerR;

        // Вычисление количества свободных мест
        int freeSeats = totalSeats - passenBook;

        // Вывод результатов
        System.out.println();
        System.out.println("Общее количество мест:" + totalSeats);
        System.out.println("Кол свободных:" + freeSeats);

        scanner.close();
    }
}
