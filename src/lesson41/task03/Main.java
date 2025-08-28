package lesson41.task03;

import lesson22.task_03.Dog;

public class Main {
    public static void main(String[] args) {
        //создаем строк и коробку
        Box<String> stringBox = new Box();
        Box<Dog> dogBox = new Box();

      /*
Наши коробки - это объекты одного и того же класса Box.
Но они параметризированы разными типами, поэтому методы
работают с разными типами данных
 */
        stringBox.addItem("Hello");
        stringBox.addItem("W");
        stringBox.addItem("J");

        dogBox.addItem(new Dog("Черный", 3));
        dogBox.addItem(new Dog("Серый", 4));
        dogBox.addItem(new Dog("Красный", 35));

        /*
Выведем на экран длину слова из первой коробки
и цвет собаки из второй коробки
 */
        String word = stringBox.getItem();
//        Dog dog = dogBox.addItem();
        System.out.println("длина строки" + word.length());
//        System.out.println("Цвет собаки" + dog.getColor());



    }
}
