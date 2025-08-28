package lesson_16;

public class Main {
    public static void main(String[] args) {
        int i = 56;

        /*



        */
        long l = i;
        System.out.println(i);
        System.out.println(i);

        /*
        Выполнить такое преобразование неявно не получиться,
        что переменная с телом long больше 8 байт чем int и тогда произошла бы
        потеря данных.
        Но мы не можем преобразовать явно с помощью (int)


        */

        long li = 2345;
        int i1 = (int) li;

        System.out.println(li);
        System.out.println(i1);
    }
}
