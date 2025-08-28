package lesson41.task03;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/*
<T> это джэнерик
он обозначает какойто  тип любой которы йбудет сюда передан
при создании объекта данного класса,
В качестве дженерика мы можем использовать любую букву и в любом
регистре и даже несколько букв
Но есть и стилистические требования к дженерикам
в качестве дженерика
 */
public class Box<T> {

    private List<T> items = new ArrayList<>();
/*
Парметр метода addItem имеет тип T - универсальный тип, который
совпадает с типом самого класса и внутреннего списка
То есть, если кто-то создаст коробку стрингов, то внутри коробки
будет создан список стрингов и этот метод тоже будет принимать
на вход объект типа String
 */

    public void addItem(T item){
        items.add(item);
    }
    /*
Данный метод универсальный и возвращает тип T - универсальный тип.
Таким образом, если кто-то создаёт коробку котов, то этот метод
тоже будет возвращать кота
 */
    public T getItem(){
        if (items.isEmpty()){
            return null;
        }

        Random random = new Random();
        int randomIndex = random.nextInt(items.size());
        return items.get(randomIndex);

    }
}
