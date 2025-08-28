package lesson30task04;

public class Cat {
    private String color;
    private int age;

    public Cat(String string, int age) {
        String String = string;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Cat{" +
                "age=" + age +
                ", color='" + color + '\'' +
                '}';
    }
}
