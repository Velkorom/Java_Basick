package lesson40.task04;
/*
import java.io.FileInputStream;
import java.io.InputStream;

public class Main {
    public static void main(String[] args) {
        /*
        задача информация о документе в файле в следующем виде:
        003| CREATED|Invoice
        Нужно вывести на экран сведения о названии документа и его номер:
        Invoice 003
        Статус отображать не нужно , его нужно просто пропустить

         */
   //     try (InputStream in = new FileInputStream("document.txt")) {
/*
Проверяем, не пустой ли файл
Если файл пустой - сразу останавливаем работу метода
 */
 //           if (in.available() == 0) {
             //   System.out.println("Файл пустой вывод невозможен");
           //     return;
         //   }

       //     StringBuilder docNumber = new StringBuilder();
     //       for (int i = 0; i < 3; i++) {
   //             docNumber.append((char) in.read());
 //           }
//            System.out.println(docNumber);

            /*
            3 пропустить байт файлов вместе с разделителями
             */
         //   in.skip(12);

            /*
       //     4. создаем новый стрингбилдер в котором будем сохранять название
     //       документа, строку будем заполнять символами пока она не закончится ,
   //         проверку окончания сделаем с помощью условия , если
 //            */
//
//            StringBuilder docTitle = new StringBuilder();
      //      while (true) {
    //            //читаем из файла следующий байт
  //              int data = in.read();
//
    //            if (data == -1) ;
  //              break;
//            }
        //    docTitle.append((char) data);
      //  }
    //    docTitle.append("").append(docNumber);
  //      System.out.println(docTitle);
//
  //          } catch(Exception e){
//                System.out.println(e.getMessage());
    //        }
  //      }
//    }
