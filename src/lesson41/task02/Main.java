package lesson41.task02;

//
//import lesson23.task04.Student;
//import lesson31.task01.Cat;
//
//public class Main {
//    public static void main(String[] args) {
//        Box box = new Box();
//
//        box.addItem(new Cat("СЕрый", 3, 5.5));

        /*
Проблема 1. Мы не можем результат работы метода getItem
напрямую записать в переменную типа Cat. Потому что метод возвращает Object,
то есть метод может вернуть всё что угодно
 */

        //Cat cat = box.getItem();
/*
Эту проблему мы можем решить явно преобразовав полученный объект
к типу Cat
 */
//        Cat cat = (Cat) box.getItem();
//        System.out.println("Цвет кота" + cat.getColor());
//
//        box.addItem("Hello world");

        /*
        проблема 2
        Если коробка вернет объект не  того класа
        мы ожидаем падение прогаммы
        и это нам соответственно не подходит
         */

//        String text = (String) box.getItem();
//        System.out.println("Длина строки" + text.length());

        /*
Решить эту проблему мы можем проверяя, какого типа данные вернул нам метод getItem()
 */



//        box.addItem(new Student("Антон", 25, 3, Degree.MASTER));
//
//        if (item instenceof String){
//            String text = (String) box.getItem();
//            System.out.println("Длина строки" + text.length());
//        }
//
//        if(ietm instanceof Cat){
//            Cat cat1 = (Cat) item;
//            System.out.println("Цвет кота" + cat1.getColor());
//
//    }
//
//   }
//}
