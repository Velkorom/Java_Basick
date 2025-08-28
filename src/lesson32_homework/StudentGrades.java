package lesson32_homework;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentGrades {

    public static void main(String[] args) {
        // Создаем HashMap для хранения имени студента (String) и его среднего балла (Double)
        // Ключ: имя, Значение: средний балл
        Map<String, Double> studentGrades = new HashMap<>();

        // Наполняем коллекцию данными
        studentGrades.put("Алексей", 4.5);
        studentGrades.put("Мария", 5.0);
        studentGrades.put("Иван", 3.8);
        studentGrades.put("Анна", 4.9);
        studentGrades.put("Дмитрий", 4.1);
        studentGrades.put("Ольга", 4.7);
        studentGrades.put("Сергей", 3.5);
        studentGrades.put("Елена", 4.6);
        studentGrades.put("Николай", 4.2);

        // --- Вывод среднего балла конкретного студента ---
        // Используем метод get(), передавая в него ключ (имя студента)
        // Он вернет значение (средний балл), соответствующее этому ключу
        String studentToFind = "Иван";
        System.out.println("Средний балл " + studentToFind + ": " + studentGrades.get(studentToFind));

        // --- Изменение среднего балла того же студента ---
        // Метод put() не только добавляет новые пары, но и обновляет существующие.
        // Если ключ уже есть, старое значение будет заменено новым.
        double newGrade = 4.2;
        studentGrades.put(studentToFind, newGrade);
        System.out.println("Новый средний балл " + studentToFind + ": " + studentGrades.get(studentToFind));

        // --- Проверка наличия студента ---
        // Используем метод containsKey(), который возвращает true, если ключ существует, и false в противном случае.
        String studentToCheck = "Мария";
        boolean isPresent = studentGrades.containsKey(studentToCheck);

        if (isPresent) {
            System.out.println("Студент " + studentToCheck + " найден в коллекции.");
        } else {
            System.out.println("Студент " + studentToCheck + " не найден в коллекции.");
        }

        // Проверяем еще одного студента, которого нет в коллекции
        studentToCheck = "Петр";
        isPresent = studentGrades.containsKey(studentToCheck);

        if (isPresent) {
            System.out.println("Студент " + studentToCheck + " найден в коллекции.");
        } else {
            System.out.println("Студент " + studentToCheck + " не найден в коллекции.");
        }
    }
}