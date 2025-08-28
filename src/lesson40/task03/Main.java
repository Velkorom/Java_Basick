package lesson40.task03;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class Main {
    public static void main(String[] args) {
        /*
Задача: прочитать первую букву из файла text40.txt
и вывести её на экран
При этом поток ввода после работы с ним нужно закрыть
 */
     /*
Конструкция try-с-ресурсами нужна для того, чтобф какой-то открытый внешний
ресурс автоматически закрывался, когда мы с ним поработали. Ресурс будет
закрыт гарантированно, независимо от того, произошла ли ошибка при работе
блока try или блок try отработал успешно
Это нам позволит не писать блок finally и не вызывать явно метод close()

Ограничение: в этой конструкции можно использовать только те ресурсы,
которые реализуют интерфейс Closeable или Autocloseable
 */
        try (InputStream in =new FileInputStream("text40.txt")){
            System.out.println((char) in.read());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }
}
