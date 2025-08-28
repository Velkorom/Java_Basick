package lesson22;

public class Main {
    public static void main(String[] args) {
        StringBuilder builder = new StringBuilder("Hello,");

        /*

         */
        char symbol = builder.charAt(2);
        System.out.println("Символ по индексу 2: " + symbol);
        /* delete - удаляет из строки подстроку (часть строки),
которая начинается с первого указанного индекса (включительно) и
заканчивается на втором указанном индексе (не включительно)
 */
        StringBuilder fruit = new StringBuilder ("Apple Lemon Orange");
        fruit.delete(6, 12);
        System.out.println(fruit);

        /*
deleteCharAt - удаляет один символ из строки по индексу
 */
        fruit.deleteCharAt(5);
        System.out.println(fruit);

        /*

         */
        StringBuilder phrase = new StringBuilder("Hello, Java");
        int indexSubString = phrase.indexOf("Java");
        System.out.println("Индекс подстроки Java: " + indexSubString);

        /*
        insert - вставляет указанную подстроку по переданному индексу
         */

        fruit.insert(5, " Grape ");
        System.out.println(fruit);

        /*
        replace - заменят старую подстроку на новую переданную  вметод с
        с указаниме индексов старой подстроки
         */

        fruit.replace(6,11," Peach ");
        System.out.println(fruit);

        /*
        reverse - разворачивает строку в обратную последовательность
         */
        StringBuilder word = new StringBuilder("hello");
        word.reverse();
        System.out.println(word);

        /*
        substring - позволяет получить подстроку и записать ее в отдельную
        перменную
         */
        String appleWord = fruit.substring(0, 5);
        System.out.println(appleWord);
        System.out.println(fruit);


        /*
toString - позволяет преобразовать
строку StringBuilder в обычную строку
         */

        String allFruits = fruit.toString();
        System.out.println(allFruits);


    }
}
