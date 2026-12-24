public class car {
 private String name;
 private int namber ;
 private double price ;

    public car(String name, int namber, double price) {
        this.name = name;
        this.namber = namber;
        this.price = price;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getNamber() {
        return namber;
    }

    public void setNamber(int namber) {
        this.namber = namber;
    }
}
