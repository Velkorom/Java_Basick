package lesson41.task04;

/*
В этом классе будет два дженерика - T, U
Это позволит параметризировать объект этого класса сразу двумя типами
 */

public class Pair<T, U> {
    private  T first;
    private U second;

    public T getFirst() {
        return first;
    }

    public void setFirst(T first) {
        this.first = first;
    }

    public U getSecond() {
        return second;
    }

    public void setSecond(U second) {
        this.second = second;
    }

    public Pair(T first, U second) {
        this.first = first;
        this.second = second;

    }
        @Override
        public String toString() {
            return String.format("Первое значение - %s%nВторое значение - %s", first, second);



    }

}
