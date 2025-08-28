package lesson41.task01;

import lesson31.task01.Cat;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        /*
Метод getSum нельзя назвать универсальным, потому что
он умеет работать только с типом данных int.
Это определено в его сигнатуре, поэтому ни с каким другим типом данных этот
метод работать не может
 */
        int result = calculator.getSum(5, 7);
        System.out.println("Результат" + result);

        List<Integer>
 numbers = new ArrayList<>();
        List<Cat> cats = new ArrayList<>();



        numbers.add(5);
        cats.add(new Cat("Черный", 3, 4.5));

       // Animal animal1 = new Bird(3.4);
       // Animal animal2 = new Tiger(80)

        /*
Так как все классы в Java наследуются от класса Object,
то это значит, что мы можем с его помощью добиться универсальности
То есть мы можем абсолютно любой объект поместить в переменную
типа Object
 */
        Object object1 = 7;
        Object object2 = "Hello";
        Object object3 = true;
        Object object4 = new Cat("Белый", 6, 8);



    }
}
