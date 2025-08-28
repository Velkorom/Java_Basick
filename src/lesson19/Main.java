package lesson19;

public class Main {
    public static void main(String[] args) {
        int[] numbers = new int[5];

                numbers[2] = 20;
        System.out.println("значение 3 - й ячейки:" + numbers[2]);
        System.out.println("значение 1 - й ячейки:" + numbers[0]);

        boolean[] booleans = new boolean[5];
        System.out.println("значение ячейки 5 масссива boolean:" + numbers[4]);

        System.out.println("значение ячейки 8 масссива boolean:" + numbers[5]);



        /*
Если мы обратимся к несуществующей ячейке массива,то будет ошибка
и программа "упадёт"
 */
// Примитивная переменная внутри себя содержит непосредственно само
// значение. Поэтому когда мы выводим её на экран мы видим это значение
      //  System.out.println(a);
        // Вывод на экран переменной ссылочного типа - Array (int[])
// Ccылочная переменная содержит адрес на значение (массив), а не
// само значение, то и в консоли мы видим "ccылку" на это значение в памяти
        System.out.println(numbers);
    }
}
