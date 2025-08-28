package lesson21;

public class Main1 {
    public static void main(String[] args) {
       String text1 = "hi";
       String text2 = "hi";
       String text3 = new String("Java");
       String text4 = new String("Java");

       /*
       Оператор == сравнивает только значение, ссылочных переменных это всего
       лишь ссылка на обЪект в памяти , поэтому переменные text1 and text2равны так как они ссылаются
       на один и тот же обЪект в пуле, а переменные text3 и text4 были созданы с помощью ключевого
       слова new значит они ссылаются на разные обЪекты в куче
        */

        System.out.println("Равны ли строки: " + (text1 == text2));
        System.out.println("Равны ли строки Java: " + (text3 == text4));

        /*

         */

        System.out.println("Равны ли строки Hi: " + text1.equals(text2));
        System.out.println("Равны ли строки Java " + text2.equals(text1));

    }
}
