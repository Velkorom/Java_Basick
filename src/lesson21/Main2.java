package lesson21;

//!!!import static jdk.internal.org.jline.utils.AttributedStringBuilder.append;

public class Main2 {
    public static void main(String[] args) {
        // обЪект изменяемый строки обЪект StringBuilder
        //
        StringBuilder text = new StringBuilder("Hello");
        System.out.println(text);

        //метод append служит дл] добавления новых символов к уже сущ.
        // в строке
        text.append("World!");
        System.out.println(text);

        /*
        Создать пустую строку StrigBuilder
        и заполнить значениями из различных переменных
         */
        String text1 = "Привет ! Меня зовут";
        String text2 = "и мне";
        String text3 = "лет";
        String name = "ьакс";
        int age = 20;

        //метод  append можно  вызывать друг за другом по цепочке
        String builder = text1 +
                " " +
                name +
                " ";

        System.out.println(builder);
    }
}
