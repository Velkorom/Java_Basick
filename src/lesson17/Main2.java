package lesson17;

public class Main2 {
    public static void main(String[] args) {
        //
         //
         //
        boolean isLidlOpen = false;
        boolean isKauflandOpen = false;

        //
        boolean canBuyGroceries = isLidlOpen || isKauflandOpen;
        System.out.println("Можем ли мы купить продукты? - " + canBuyGroceries);
    }
}
