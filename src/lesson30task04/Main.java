package lesson30task04;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Cat> cats = new HashSet<>();

        cats.add(new Cat("Черный кот", 3));
        cats.add(new Cat("белый кот", 4));
        cats.add(new Cat("красный кот", 6));
        cats.add(new Cat("синий кот", 7));

        System.out.println("Все коты");
        for (Object cat : cats){
            System.out.println(cat);
        }
    }
}
