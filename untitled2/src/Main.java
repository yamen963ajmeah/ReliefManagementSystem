import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Main {


    public static void main(String[] args) {
        List<Product> list = new ArrayList<>();
        list.add(new Product("Laptop", 900.0));
        list.add(new Product("Mouse", 25.0));
        list.add(new Product("Keyboard", 50.0));
        list.add(new Product("Monitor", 250.0));
        list.add(new Product("USB Cable", 25.0));
        list.add(new Product("Headset", 80.0));
    Collections.sort(list);
    for (Product p : list){
        System.out.println(p.name+"-"+p.price);
    }
        System.out.println(list.get(0).compareTo(list.get(1)));
Set <Product> pro=new TreeSet<>();
        pro.add(new Product("Laptop", 900.0));
        pro.add(new Product("Mouse", 25.0));
        pro.add(new Product("Keyboard", 50.0));
        pro.add(new Product("Monitor", 250.0));
        pro.add(new Product("USB Cable", 25.0));
        pro.add(new Product("Headset", 80.0));
        System.out.println(pro.size());
for (Product p: pro){
    System.out.println(p.name);
}



    }


}