package lesson30task01;

import java.util.ArrayList;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        // создание авто сортируемого сета
        SortedSet<String> fruits = new TreeSet<>();


        fruits.add("Peach");
        fruits.add("Apple");
        fruits.add("Banane");
        fruits.add("Pear");
        fruits.add("Lemon");
        fruits.add("Peach");

        System.out.println(fruits);

        boolean result = fruits.add("Peach");
        System.out.println("Произошло ли  добавление Peach" + result);
        System.out.println(fruits);

        boolean result1 = fruits.add("Pineaple");
        System.out.println("произошла добавление " + result1);
        System.out.println(fruits);

        if (result1) {
            System.out.println("фрукт был доб");

        } else {
            System.out.println("фрукт не был доб");
        }

        System.out.println("сет пустой?" + fruits.isEmpty());

        System.out.println("размер сета" + fruits.size());


        //метод first и last получить первый и последний элем

        String firstElement = fruits.first();
        System.out.println("первый элем " + firstElement);
        System.out.println("последний элемент " + fruits.last());

        System.out.println("есть ли банан ? " + fruits.contains("Banane"));
        System.out.println("есть ли яблоко ? " + fruits.contains("Apple"));

        List<String> fruitsList =new ArrayList<>();
        fruitsList.add("Banane");
        fruitsList.add("Apple");
        fruitsList.add("Pineaple");
        fruitsList.add("Peach");

        System.out.println(fruitsList);

        result = fruits.containsAll(fruitsList);
        System.out.println(result);

        // метод conteinsAll проверяет есть ли в сети все элементы
        // из этой коллекции которую мы передали в качестве аргумента
        // Возвращает true если в сете есть все элементы

        fruitsList.add("Potato");
        result = fruits.containsAll(fruitsList);
        System.out.println("Содержит ли сет fruits те же элементы ? " + result);


        // метод remove() удаляет из сета переданный обЪект
        // при этом возвращает true если обЪект был удален

        result = fruits.remove("Apple");
        System.out.println("Удалилась ли яблоко" + result);
        System.out.println(fruits);

        //метод removeAll удаляет из сета все элементы которые
        //есть в коклекции

        fruits.removeAll(fruitsList);
        System.out.println(fruits);

        // метод clear() полность удаляет сет
        fruits.clear();
        System.out.println(fruits);


    }
}
