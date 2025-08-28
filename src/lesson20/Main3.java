package lesson20;

public class Main3 {
    public static void main(String[] args) {
        /*
Задача: написать метод, который на вход принимает число,
и если оно чётное, то возвращает это же число увеличенное на 1.
А если число нечетное, возвращает квадрать этого числа
 */
        System.out.println(incOrPow(8));
        System.out.println(incOrPow(11));
    }
    public static int incOrPow(int number){
        if (number % 2 == 0) {
            return ++ number;
        } else {
            int resultPow = number * number;
            return resultPow;
        }
    }
}
