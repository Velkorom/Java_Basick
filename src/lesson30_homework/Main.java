package lesson30_homework;

import java.util.SortedSet;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {

        SortedSet<String> name = new TreeSet<>();

        name.add("Jack");
        name.add("John");
        name.add("Ada");
        name.add("Bill");
        name.add("Leon");
        name.add("John");

        System.out.println(name);

    }
}
