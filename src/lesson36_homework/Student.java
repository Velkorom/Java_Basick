package lesson36_homework;

// Класс Student, представляющий студента
class Student {
    // Поля класса для хранения данных о студенте
    private String name; // Имя студента
    private int age; // Возраст студента
    private String specialty; // Специальность студента

    // Конструктор для инициализации объекта Student
    public Student(String name, int age, String specialty) {
        this.name = name;
        this.age = age;
        this.specialty = specialty;
    }

    // Геттеры для доступа к приватным полям
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getSpecialty() {
        return specialty;
    }

    // Переопределение метода toString() для удобного вывода информации о студенте
    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", specialty='" + specialty + '\'' +
                '}';
    }
}