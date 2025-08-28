package lesson41.task02;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Box {
    /*
    Коробка должна уметь хранить объекты любого типа,
    для этого внутри коробки создаём список и параметризуем его
    типом Object
     */
    private List<Object> items = new ArrayList<>();
/*
Этот метод позволяет положить в коробку какоё-то объект
Метод имеет входящий параметр типа Object - это даёт возможность
передать в метод объект любого типа
 */

    public void addItem(Object item){
        items.add(item);
    }
    public Object getItem(){
        if(items.isEmpty()){
            return null;
        }
        Random random = new Random();
        // Генерируем случайное число
        int randomIndex = random.nextInt(items.size());
        // Возвращаем объект списка по случайно сгенерированному индексу
        return items.get(randomIndex);

    }
}
