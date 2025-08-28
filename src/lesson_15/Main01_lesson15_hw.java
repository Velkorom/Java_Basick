package lesson_15;

public class Main01_lesson15_hw {
    public static void main(String[] args) {

        //Исходные данные: конфета стоит 3 у.е., у Вас есть 27 у.е. Напишите
        // программу, которая сохраняет эти данные в переменных, вычисляет и выводит
        // в консоль, сколько конфет Вы можете купить.

        short candyC = 3;
        int haveD = 27;
        double last = haveD / candyC;
        System.out.println(last);
    }
}
