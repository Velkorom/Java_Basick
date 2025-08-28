package lesson26_homework;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        Book book1 = new Book("novel", 100, 546);

        Book book2 = book1;

        book2.setAge(101);

        //клонирование обЪекта
        Book book3 = book1.clone();
        book3.setAge(102);
    }
}
