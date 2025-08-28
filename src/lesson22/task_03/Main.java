package lesson22.task_03;

public class Main {
    public static void main(String[] args) {

        Dog dog1 = new Dog("Овчарка", 5, 25.5);
        System.out.println("Порода нашей собаки; " + dog1.breed);

        Dog dog2 = new Dog("Йорк", 4);

        Dog dog3 = new Dog();
    }
}
