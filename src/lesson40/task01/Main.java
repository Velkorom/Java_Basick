package lesson40.task01;

public class Main {
    public static void main(String[] args) {
        System.out.println("Start program");

        int x = 10;
        int y = 5;

        try {
            System.out.println("начало трай try");


            int result = x/y;
            System.out.println("результат блока try" + result);
            System.out.println("конец блока try");
        } catch (ArithmeticException e) {
            System.out.println("начало блока catch");
            System.out.println("ошибка " + e.getMessage());
            System.out.println("конец catch");

        } finally {
            /*
            Блок finally является необязательным блоком конструкции try-catch
Суть его в том, что он отрабатывает гарантированно, независимо от того,
возникнет ошибка в блоке try или нет

             */
            System.out.println("что то выполняется в любом случае");
        }
        System.out.println("программа успешно завершена");

    }
}
