package lesson40.task02;

import com.sun.jdi.event.ExceptionEvent;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;



public class Main {
    public static void main(String[] args) {
        /*
        Задача прочитать первую букву из файла test40.text
        и вывести ее на экран
        при этом ввода после работы с ним нужно закрыть

         */
        InputStream in = null;
        try {
            //способ 1 при помощи имени файла
            in = new FileInputStream("text40.txt");

            //2 способ
            File file = new File("text.txt");
            in = new FileInputStream(file);

            System.out.println((char) in.read());

        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            try {


                in.close();

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
            }
        }
    }
