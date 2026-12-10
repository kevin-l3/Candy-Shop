
/**
 * Write a description of class SweetShoppeDriver here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SweetShoppeDriver {
    public static void main(String[] args) {
        
        Candy[] shopBin = new Candy[6];

        shopBin[0] = new Candy("Skittles", 4.50, 25);
        shopBin[1] = new Candy("Hersheys", 12.99, 10);
        shopBin[2] = new Candy("KitKat", 4.50, 30);
        shopBin[3] = new Candy("Sour Patch Kids", 8.25, 15);
        shopBin[4] = new Candy("Candy Corn", 3.75, 40);
        shopBin[5] = new Candy("Almond Joy", 6.00, 20);
        
        CandyInventory.printInventory(shopBin);
        System.out.println(CandyInventory.totalInventoryValue(shopBin));
        
        if (CandyInventory.linearSearchByName(shopBin, "Skittles") != -1) {
            shopBin[CandyInventory.linearSearchByName(shopBin, "Skittles")].sellPounds(5);
            System.out.println("5 pounds of " + shopBin[CandyInventory.linearSearchByName(shopBin, "Skittles")].getName() + " sold.");
            System.out.println(shopBin[CandyInventory.linearSearchByName(shopBin, "Skittles")].toString());
        }
        
        CandyInventory.selectionSort(shopBin);
        CandyInventory.printInventory(shopBin);
        System.out.println("Index of Skittles " + CandyInventory.binarySearch(shopBin, new Candy("Skittles", 4.50, 25)));
        System.out.println("Index of Fake " +  CandyInventory.binarySearch(shopBin, new Candy("Fake", 450, 35)));
    }
}
