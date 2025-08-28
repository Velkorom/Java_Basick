package lesson_16;

public class Main2 {
    public static void main(String[] args) {
        // Прпимитивный тип - int
        int number = 17;
        System.out.println(number);

        // Ссылочный тип - String
        String phrase = "Hello, world";
        System.out.println(phrase);

        /* Визуальные отличия
        Примитивная переменная тип выделен ооранжевым цветом и с маленькой буквы
        Ссылочная переменная хранит ссылку на область памяти, в которой храниться значение

        Дополнения
        Ссылочнвй переменные обладает набором методов, которые можно использовать для
        удобства работы с данными.

        */


        int length = phrase.length();
        System.out.println("Длина строки");
        System.out.println(length); // 13
        //H e l l o ,  w o r l d !
        //0 1 2 3 4 5 6 7 8 9 10 12

        /*
        В метод charAt мы передаем индекс,  а в ответ возвращаем символ
        под этим индексом
         */
        char symbol = phrase.charAt(5);
        System.out.println(symbol);
    }
}
