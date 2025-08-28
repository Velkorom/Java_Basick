package lesson23.task02;

public class Main {
    public static void main(String[] args){
        Person person1 = new Person(2123, "Alex", 30);

        /*
        так так поля класса Person созданны как приватные поля доступа к ним нет

         */

        System.out.println(
                "Data user: " + person1.getId() + ", "
                + person1.getName() + ", " + person1.getAge()

        );
        //мы не можем внести изменения
        //person1.age = 31;


        //для измененя приватных полей если прописан сеттер
        //нам необх его вызвать и новое значение передать
        //в круглые скобки
        person1.setAge(-31);
        System.out.println(person1.getAge());

        //изменяем значение age на отрицательное
        person1.setAge(-31);
person1.setAge(201);
        System.out.println(person1.getAge());

        //изменения значения имени
        person1.setName("");
        person1.setName("K");
        person1.setName("ЛЛ");

        System.out.println(person1.getName());

        person1.greet();
    }
}
