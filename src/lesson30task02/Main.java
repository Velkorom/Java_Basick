package lesson30task02;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        Set<String> treeSet = new TreeSet<>();
        Set<String> hashSet = new HashSet<>();
        Set<String> linkedHashSet = new LinkedHashSet<>();

        treeSet.add("CCC");
        treeSet.add("bbb");
        treeSet.add("eee");
        treeSet.add("aaa");
        treeSet.add("ddd");
        treeSet.add("bbb");

        hashSet.add("CCC");
        hashSet.add("bbb");
        hashSet.add("eee");
        hashSet.add("aaa");
        hashSet.add("ddd");
        hashSet.add("bbb");

        linkedHashSet.add("CCC");
        linkedHashSet.add("bbb");
        linkedHashSet.add("eee");
        linkedHashSet.add("aaa");
        linkedHashSet.add("ddd");
        linkedHashSet.add("bbb");

        // + автоматическая сортировка элементов

        System.out.println("TreeSet: ");
        System.out.println(treeSet);

        // высокая скорость порядок не важен

        System.out.println("HashSet: ");
        System.out.println(hashSet);

        // + сохраняется порядок добавления элементов

        System.out.println("LinkedHashSet: ");
        System.out.println(linkedHashSet);

    }
}
