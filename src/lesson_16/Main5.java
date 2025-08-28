package lesson_16;

import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        /*

         */

        System.out.println("Введите число : ");
        int number = scanner.nextInt();
        System.out.println("Ваше число -  " + number);
        // Этот метод счтает только символ переноса строки
        // не видим и следующий метод
        scanner.nextLine();

        System.out.println("Введите число : ");
        String phrase = scanner.nextLine();
        System.out.println("Вы ввели -  " + phrase);


    }
}
