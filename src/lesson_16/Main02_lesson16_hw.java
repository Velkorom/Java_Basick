package lesson_16;

import java.util.Scanner;

public class Main02_lesson16_hw {
    public static void main(String[] args) {

        /*
        Исходные данные: есть длина и ширина погрузочного пространства
        корабля, а также длина и ширина морского контейнера. Напишите
        программу, которая запрашивает эти данные у пользователя, сохраняет
        эти данные в переменных, вычисляет и выводит в консоль, сколько
        контейнеров может перевезти корабль.
         */

        int a = 300;// длина корабля
        int b = 100;// ширина корабля
        int c = 10;//  длина контейнера
        int d = 3;//   ширина контейнера


        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите длину корабля: ");
        int длинаКорабля = scanner.nextInt();
        System.out.println("Введите ширину корабля: ");
        int ширинаКорабля = scanner.nextInt();
        System.out.println("Введите длину контейнера: ");
        int длинаКонтейнера = scanner.nextInt();
        System.out.println("Введите ширину контейнера: ");
        int ширинаКонтейнера = scanner.nextInt();



        int sigma = (длинаКорабля / длинаКонтейнера) * (ширинаКорабля / ширинаКонтейнера);

        System.out.println("Корабль может перевезти: " + sigma + " контейнеров.");
    }
}
