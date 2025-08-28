package lesson31.task01;


import lesson31.task01.Cat;

public class Main {
    public static void main(String[] args) {
        //сравнение примитивных
        int x = 5;
        int y = 5;

        //при помощи оператора == сравниваются значения переменных
        // для примитивных переменных значения хранятся непосредственно в перменных
        // поэтому в данном случае мы сравниваем два значения 5 и 5

        boolean result = x == y;
        System.out.println("равны ли переменные x и y " + result);

        // Сравнение обЪектов
        Cat cat1 = new Cat("черный ", 4, 4.46);
        Cat cat2 = new Cat("черный", 4, 4.46);

        result = cat1 == cat2;
        System.out.println("результат сравнения котов через ==  " + result);
    }
}
