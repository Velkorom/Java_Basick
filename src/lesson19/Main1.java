package lesson19;

import java.util.Arrays;

public class Main1 {
    public static void main(String[] args) {
        // янвая инициализация массива
        double[] doubleNumbers = {5.4, 2.37, 7, 10.6, 4};

        System.out.println("последний элемент массива: " + doubleNumbers[4]);
        System.out.println(Arrays.toString(doubleNumbers));

        // явная инициализация массива строк
        String[] words = {"Hello", "I", "study"};

        System.out.println(words[1]);
        System.out.println(Arrays.toString(words));

        // необходимо заменитть 4 й элемент массива words на java

        words[3] = "Java";
        System.out.println(Arrays.toString(words));

    }
}
