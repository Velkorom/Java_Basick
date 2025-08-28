package lesson17;

public class Main1 {
    public static void main(String[] args) {
        boolean b1 = true;
        boolean b2 = false;

        System.out.println(b1);
        System.out.println(b2);

        int a = 7;
        int c = 10;

        //Оператор сравнение
        // > < >= <= == !=
        boolean result = a > c; // 7>10 -> False
        System.out.println(result);

        boolean result1 = a >= 7; // 7>=7 -> true
        System.out.println(result1);

        System.out.println(c == 10); // 10 -> true

        System.out.println(c != a); // не равно

        //Логические операторы
        //&& (И), ....    !(не)
        boolean morning = false;
        boolean evening = true;
        boolean summer = true;
        boolean winter =false;

        boolean logicResult = winter && evening;
        System.out.println(logicResult); // false && true -> false
        System.out.println("Сейчас утро и зима" + (morning && winter)); // false и false ->false

        System.out.println(morning || summer);// true
        System.out.println(morning || winter);//false

        System.out.println(!winter);//true

        System.out.println("Сейчас летний вечер или зимний вечер - " +
                (summer && evening || winter || morning)); //




    }
}
