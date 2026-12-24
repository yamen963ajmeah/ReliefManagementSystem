import java.util.Comparator;

public class Product implements Comparable<Product> {
    String name;
    double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

@Override
public int compareTo(Product o) {
    return Double.compare(price,o.price);}

public int compare(Product a , Product b){
return Integer.compare(a.name,b.name);}
}