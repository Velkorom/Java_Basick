package lesson20;

public class Main2 {
    public static void printSum(int[] array){
        int sum = 0;
        for (int element : array){
            sum += element;
        }
        System.out.println("Сумма элементов массива: " + sum);
    }
    public static void main(String[] args) {
        int[] numbers1 = {7, 3, 5, 10};
        int[] numbers2 = {2, 5, 3};

        /*

         */
        /*
Написать два метода. Первый метод должен считать сумму
чисел массива и выводить её на экран.
Второй метод должен считать сумму чисел массива и возвращать её
 */
      printSum(numbers1);

      int result = getSum(numbers2);
        System.out.println("Рез" + result);
    }

    /*
Отличие метода, который что-то возвращает от void:
1. Вместо void мы указываем тот тип, данные которого мы собираемся вернуть
2. Метод, возвращающий значение, обязан содержать ключевое слово return и тип данных
   после return должен совпадать с типом указанном в контракте
3. Результат работы такого метода мы можем сохранить в переменную того же типа,
   который возвращается
 */

    public static int getSum(int[] array){
        int sum = 0;
        for (int element : array){
            sum += element;
        }
        return sum;
    }
}
