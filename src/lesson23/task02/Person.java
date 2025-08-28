package lesson23.task02;

/*
Данный класс Person имеет ограничения. Нашей целью было не дать изменять поле id
и наложить ограничения по изменению на поля name и age. Поэтому к каждому полю
мы добавили модификатор private. Но так значение каждого поля мы хотим получать
вне класса мы добавили 3 геттера.
Для поля id мы не создавали сеттера, так как его не нужно изменять
Для полей name и age добавили, но с дополнительными проверками, чтобы происходило
только если проверки пройдены
 */

public class Person {
    // поля класса
    private int id;
    private String name;
    private int age;

    //создаем конструктор со  всеми полями

    public Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
    // создаем геттеры для доступа к знаниям

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // создаем сеттеры для полей name и age Поле id оставляем неизменяем


    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        if (age < 0){
            System.out.println("Укажите положительное значение");
        } else if (age > 200) {
            System.out.println("Укажите возраст меньше 200");
        } else {
            this.age = age;
        }
    }

    // создадим метод приветствия
    public void greet(){
        System.out.println("Hi, my name - " + name);
    }
}
