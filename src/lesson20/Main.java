package lesson20;

public class Main {
    public static void main(String[] args) {
        String[] fruits = {"Apple", "Orange", "Lemon", "Peach", "Banana"};
        String[] names = {"Mary", "Bob", "Tom", "James"};

        /*

         */
        // Проще использовать базовый for , т к нам не прийдеться создавать отдельно
        //
        for(int i = 0; i < fruits.length; i++){
            System.out.println(i + 1 + ". " + fruits[i]);
        }

        for (int i = 0; i < names.length; i++) {
            System.out.println(i + 1 + ". " + names[i]);
        }
    }
}
