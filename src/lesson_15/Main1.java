package lesson_15;

public class Main1 {
    public static void main(String[] args) {

        //Преобразование типов (явное и неявное)

        int numInt = 10;
        double numDouble = numInt; // Неявное преобразование (int в double)
        System.out.println("Неявное преобразование: " + numDouble);

        double anotherDouble = 3.14;
        int numInt2 = (int) anotherDouble; // Явное преобразование (double в int)
        System.out.println("Явное преобразование: " + numInt2);
    }
}
