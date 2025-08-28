package lesson30task03;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
       // String[] array = {"bbb", "eee", "ddd", "aaa", "cccc", "eee"};
        String[] array = {"bbb", "eee", "ddd", "aaa", "cccc",};

        System.out.println("Исходный массив");
        System.out.println(Arrays.toString(array));

        // итерация добавление элем
        Set<String> hashSet1 =new HashSet<>();

        for (String element : array){
            hashSet1.add(element);
        }
        System.out.println(hashSet1);

        // способ 2 метод Arrays.asList (при использования данного
        // метода сначала  преобразовать массив в список
        List<String> list = Arrays.asList(array);
        Set<String> hashSet2 = new HashSet<>(list);

        System.out.println(hashSet2);

        //способ 3 метод Collections.addAll()
        Set<String> hashSet3 = new HashSet<>();
        Collections.addAll(hashSet3, array);

        System.out.println(hashSet3);

        // 4 способ используем стримы
        Set<String> hashSet4 = Arrays.stream(array).collect(Collectors.toSet());
        System.out.println(hashSet4);

        // 5 способ Метод Set.of()
        Set<String> hashSet5 = Set.of(array);
        System.out.println(hashSet5);
    }
}
