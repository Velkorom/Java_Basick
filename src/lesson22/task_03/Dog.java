package lesson22.task_03;

public class Dog {
    String breed;
    int age;
    double weight;

    /*
    Конструктор служит для создания обЪекта с определенными характеристиками
    Конструктор вызывается в момент создания обЪекта и заполняет обЪект переданными
    в вызов конструктора
     */

    public Dog(String breed, int age) {
        this.breed = breed;
        this.age = age;
    }

    public Dog(String breed, int age, double weight) {
        this.weight = weight;
        this.age = age;
        this.breed = breed;


    }

    public Dog(String breed) {
        this.breed = breed;
    }

    public Dog() {
    }

    public Dog(String breed, double weight, int age) {
        this.breed = breed;
        this.weight = weight;
        this.age = age;
    }
}
