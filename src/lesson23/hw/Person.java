package lesson23.hw;

public class Person {
    String name;
    String email;
    int numberPhone;
    int age;

    public Person(String name, String email, int numberPhone, int age){
        this.name = name;
        this.email = email;
        this.numberPhone = numberPhone;
        this.age = age;

    }

    public void say(){
        System.out.println("hello, i am " + name);
    }
}
