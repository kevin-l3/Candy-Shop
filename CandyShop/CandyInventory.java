
/**
 * Write a description of class CandyInventory here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CandyInventory
{
    public static void printInventory(Candy[] bin) {
        for (int i = 0; i < bin.length; i++) {
            System.out.print(i + " - ");
            System.out.println(bin[i]);
        }
    }
    
    public static double totalInventoryValue(Candy[] bin) {
        double sum = 0.0;
        for (int i = 0; i < bin.length; i++) {
            sum += bin[i].getPricePerPound() * bin[i].getStockPounds();
        }
        return sum;
    }
    
    public static int linearSearchByName(Candy[] bin, String targetName) {
        for (int i = 0; i < bin.length; i++)  {
            if (bin[i].getName().equalsIgnoreCase(targetName))
                return i;
        }
        return -1;
    }
        
    public static void selectionSort(Candy[] bin) { 
        for (int i=0; i<bin.length-1; i++){
            int minIndex = i;
            
            // find the index of the smallest element in the unsorted region.
            
            for (int j = i+1; j<bin.length; j++){
                if (bin[j].compareTo(bin[minIndex]) < 0){
                    
                    minIndex = j;
                }
                
                
            }
            
            // swap the found minimum into position i
            Candy temp = bin[i];
            bin[i] = bin[minIndex];
            bin[minIndex] = temp;
        }
    }
    
    public static int binarySearch(Candy[] bin, Candy target){
        int low = 0;
        int high = bin.length-1;
        
        while (low<=high){
            int middle = (low+high)/2;
            
            if (bin[middle].compareTo(target)==0){
                return middle;
            }
            else if (bin[middle].compareTo(target) < 0)
                low = middle +1; // eliminate upper
            else if (bin[middle].compareTo(target) > 0)
                high=middle-1;
        }
        return -1;
    }
    }
