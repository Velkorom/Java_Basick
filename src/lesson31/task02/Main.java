package lesson31.task02;


import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        Set<Integer> numbers = new TreeSet<>();
        numbers.add(5);
        numbers.add(4);
        numbers.add(3);
        numbers.add(2);
        numbers.add(1);

        System.out.println(numbers);


        Integer number1 = 5;
        Integer number2 = 4;
        Integer number3 = 3;

        // метод compareTo сравнивает для которого он был вызван первое значение
        // со значением которое было передагоно в качестве аргумента(второе значение)
        //Возможны результаты
        //если первое
         //если первое

        int result = number1.compareTo(number2);
        System.out.println("результтат сравнения 5 и 4: " + result);

        result = number2.compareTo(number1);
        System.out.println("результтат сравнения 4 и 5: " + result);

        result = number1.compareTo(number3);
        System.out.println("результтат сравнения 5 и 5: " + result);



    }
}
