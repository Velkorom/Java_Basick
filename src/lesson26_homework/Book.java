package lesson26_homework;
/*
Напишите класс Книга.
У Книги должны быть характеристики - год издания, название, имя автора.
Напишите класс Main с методом main, в нём создайте объект книги с любыми значениями характеристик.
Создайте вторую переменную для книги и присвойте в эту переменную значение первой переменной.
Убедитесь, как мы делали это на занятии, что это одна и та же книга, а не две книги.
Доработайте класс Книга так, чтобы он поддерживал клонирование.
При помощи метода clone создайте копию книги.
Убедитесь, что это действительно два объекта книги, а не одна и та же книга.
 */

public class Book implements Cloneable {
    private String novel;
    private int age;
    private int numberOfPages;

    public Book(String novel, int age, int numberOfPages) {
        this.novel = novel;
        this.age = age;
        this.numberOfPages = numberOfPages;
    }

    @Override
    protected Book clone() throws CloneNotSupportedException {
        return (Book) super.clone();
    }

    public String getNovel() {
        return novel;
    }

    public void setNovel(String novel) {
        this.novel = novel;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }
}
