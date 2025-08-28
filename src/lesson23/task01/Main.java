package lesson23.task01;

public class Main {
    public static void main(String[] args){
        Person person1 = new Person(2123, "Alex", 30);
        System.out.println("Data user: " + person1.id + ", " + person1.name + ", " + person1.age);

        person1.age = 31;
        System.out.println("New age user: " + person1.age);

        person1.greet();
    }
}
