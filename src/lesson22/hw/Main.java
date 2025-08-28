package lesson22.hw;

public class Main {
    public static void main(String[] args) {
        Person person = new Person();

        person.name = "Roman";
        person.email = "ssdsff@gamil.com";
        person.numberPhone = 103;
        person.age = 24;

        System.out.println("Вид: человек обыкновенный "
                +  person.name + " почта: "
                +  person.email + " номер телефона: "
                +  person.numberPhone + " возраст:  "
                +  person.age );
    }
}
