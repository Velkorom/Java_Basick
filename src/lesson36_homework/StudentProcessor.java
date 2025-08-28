package lesson36_homework;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.stream.Collectors;

// Главный класс для выполнения задачи
public class StudentProcessor {

    public static void main(String[] args) {
        // Создание списка студентов и его наполнение
        List<Student> students = new ArrayList<>();
        students.add(new Student("Иван", 20, "Информатика"));
        students.add(new Student("Мария", 22, "Математика"));
        students.add(new Student("Петр", 21, "Информатика"));
        students.add(new Student("Анна", 19, "Физика"));
        students.add(new Student("Сергей", 23, "Математика"));
        students.add(new Student("Елена", 20, "Информатика"));
        students.add(new Student("Алексей", 24, "Физика"));

        // Группировка студентов по специальности с использованием Stream API
        // Collectors.groupingBy() создает Map<String, List<Student>>
        // где ключ - это специальность, а значение - список студентов этой специальности
        Map<String, List<Student>> studentsBySpecialty = students.stream()
                .collect(Collectors.groupingBy(Student::getSpecialty));

        // Вывод сгруппированных данных
        System.out.println("Студенты, сгруппированные по специальности:");
        studentsBySpecialty.forEach((specialty, studentList) -> {
            System.out.println("--- " + specialty + " ---");
            studentList.forEach(System.out::println);
        });

        System.out.println("\n-------------------------------------");

        // Вычисление среднего возраста всех студентов
        // mapToInt(Student::getAge) преобразует поток объектов Student в поток примитивных int
        // average() вычисляет среднее значение
        double averageAge = students.stream()
                .mapToInt(Student::getAge)
                .average()
                .orElse(0.0); // orElse(0.0) используется на случай, если список пуст

        // Вывод среднего возраста
        System.out.println("Средний возраст всех студентов: " + String.format("%.2f", averageAge));
    }
}
