package lesson23.task01;

public class Person {
    // поля класса
    int id;
    String name;
    int age;

    //создаем конструктор со  всеми полями

    public Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    // создадим метод приветствия
    public void greet(){
        System.out.println("Hi, my name - " + name);
    }
}
