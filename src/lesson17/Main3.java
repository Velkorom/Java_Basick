package lesson17;

public class Main3 {
    public static void main(String[] args) {
        //// Напишите программу, которая определяет, можно ли сейчас идти гулять.
        ////Программа должна иметь две переменных – isWeekend и isRain.
        ////Гулять можно идти, если сейчас выходные и нет дождя.
        ////Выведите результат её работы на экран таким образом – «Можно ли
        ////сейчас гулять? – true/false».
         //
         //
        boolean isWeekend = false;
        boolean isRain = true;

        // Можем ли мы идти гулять?
        boolean canWalk = isWeekend && !isRain;

    }
}
