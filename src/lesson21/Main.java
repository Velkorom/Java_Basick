package lesson21;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*

         */

        /*

         */

        Scanner scanner = new Scanner(System.in);

        //
        Scanner scanner1 = new Scanner(System.in);

        /*

         */

        //
        String text = "Hello, world!";

        // На самом деле мы млжем создавать строки используя стандартный синтаксис
        String text1 = new String("Hello!");

        // Так как String - один из самых популярных и часто используемых типов данных,
        //для него сделано исключение и придуман упрощенный синтаксис

        System.out.println(text);
        System.out.println(text1);

        String text2 = new String("Hello");
        System.out.println(text2);

        /*
        ДЛя строк существует синтаксис и простота не единственный плюс такого подхода

        Когда мы используем упрощенный синтаксис и создаем переменные строкого типа с
        одинаковым значением , то фактически не происходит создание дубликата строки в памяти.

         */
        String text3 = "Java";
        String text4 = "Java";

        /*
        Здесь происходит создание нового обЪекта строки, а не изменение старого
        поэтому Text4 будет ссылаться на новую строку "Java",
        text3 продолжит ссылаться на старый обЪект "Java"
         */

        text4 =text4 + "!!!";

        System.out.println(text3);
        System.out.println(text4);

        /*
        здесь мы удалили ссылки на следующие обЪекты, а значит на обЪекты
        "Java" и "Java!!" не ссылается ни одна переменная .
                 Эти обЪекты удалены с помощью Сборщика мусора (Garbage collector)*/
    }
}
