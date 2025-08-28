package lesson40.task05;

import java.io.*;

public class Main {
    public static void main(String[] args) {
        /*
        задача скопировать содержимое
        файла source.txt в файл target.txt
         */
        try(InputStream inputStream = new FileInputStream("source.txt");
        BufferedInputStream in = new BufferedInputStream(inputStream);
        BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream("target.txt"))
          ){
    byte[] data = inputStream.readAllBytes();

            //записываем все байты в
            out.write(data);

            //мы можем в файле перенести информацию  в следующую стоку
            //используя специальный символ возврата n
          //  String symbol = "/n";
            //out.write(symbol.get);


        } catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
