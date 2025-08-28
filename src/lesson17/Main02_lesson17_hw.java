package lesson17;

import java.util.Scanner;

public class Main02_lesson17_hw {
    public static void main(String[] args) {
        /*
        Напишите программу, которая запрашивает у пользователя
        три числа. Выведите на экран фразу "Сумма трёх чисел
        положительная и чётная", если это так. Для всех остальных
        случаев нужно просто выводить сумму трёх чисел на экран.
         */

        int a = 10;
        int b = 20;
        int c = 30;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число: ");
        int число1 = scanner.nextInt();
        System.out.println("Введите число: ");
        int число2 = scanner.nextInt();
        System.out.println("Введите число: ");
        int число3 = scanner.nextInt();

        int sigma = (число1 + число2 + число3) ;
        System.out.println("Сумма трех чисел положительна  " + sigma);
        if (sigma % 2 == 0) {
            System.out.println("Четное");
        } else {
            System.out.println("Нечетное");
        }
    }
}
