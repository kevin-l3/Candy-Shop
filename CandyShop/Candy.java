/**
 * Write a description of class Candy here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Candy implements Comparable<Candy> {
    private String name;
    private double pricePerPound;
    private int stockPounds;
    
    public Candy (String name, double pricePerPound, int stockPounds){
        this.name = name;
        this.pricePerPound = pricePerPound;
        this.stockPounds = stockPounds;
    }
    
    public String getName(){
        return name;
    }
    
    public double getPricePerPound(){
        return pricePerPound;
    }
    
    public int getStockPounds(){
        return stockPounds;    
    }
    
    public void sellPounds(int pounds){
        if (stockPounds>= pounds){
            stockPounds-=pounds;
        }
        else
        System.out.println("Insufficient stock for " + name);
    }
    
    public int compareTo(Candy other){
        if (this.pricePerPound < other.pricePerPound){
            return -1;
        }
        else if (this.pricePerPound>other.pricePerPound){
            return 1;
        }
        else {
            if ((this.name).compareTo(other.name)==-1){
                return 1;
            }
            else
                return -1;
    }
    
    
    }
    public String toString(){
        return String.format("%s ($%.2f) - %d lbs in stock", name, pricePerPound, stockPounds);
    }
}
