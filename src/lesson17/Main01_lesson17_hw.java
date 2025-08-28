package lesson17;

import java.util.Scanner;

public class Main01_lesson17_hw {
    public static void main(String[] args) {

        /*
        Напишите программу, которая запрашивает у пользователя
        число. Если введённое число делится нацело на три,
        вывести на экран – «Ваше число делится на три». Если
        нет – вывести на экран – «Ваше число не делится на три».
         */

        int a = 10;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число: ");
        int число1 = scanner.nextInt();

        int sigma = число1 / 3 ;
        System.out.println("Ваше число делится на три  " + sigma);
        if (sigma % 2 == 0) {
            System.out.println("Верное решение!");
        } else {
            System.out.println("Молодец, приходи еще!");
        }
    }
}
