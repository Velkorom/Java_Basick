package lesson_16;

import java.util.Scanner;
public class Main01_lesson16_hw {
    public static void main(String[] args) {

        /*
        Исходные данные: есть количество рядов сидений в салоне самолёта,
        количество сидений в каждом ряду, а также количество пассажиров,
        которые купили билет на этот самолёт. Напишите программу,
        которая запрашивает эти данные у пользователя, сохраняет эти данные
        в переменных, вычисляет и выводит в консоль, сколько
        свободных мест осталось в самолёте.
         */
        int a = 10;
        int b = 6;
        int c = 10;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите количество рядов сидений: ");
        int рядовСидений = scanner.nextInt();
        System.out.println("Введите количество сидений в ряду: ");
        int колСидРяду = scanner.nextInt();
        System.out.println("Введите количество купленных билетов: ");
        int пассажировКупБилет = scanner.nextInt();



        int sigma = (рядовСидений * колСидРяду) - пассажировКупБилет;
        System.out.println("Дамы и господа купленных билетов осталось: " + sigma);

    }
}
