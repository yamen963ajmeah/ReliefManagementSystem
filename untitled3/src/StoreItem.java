public abstract class StoreItem implements Discountable {

    private String id;
    private String title;
    private double price;

    public StoreItem (String id , String title , double price){
        this.id=id;
        if (title==null||title.isEmpty()){
            this.title="Untitled Item";
        }
        else
            this.title=title;

        this.price=price;
if(price<0)
    this.price=0.0;
else {
    this.price=price;
}
    }

public abstract void getCategory();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
@Override
void applydiscount(double percent){
        if(percent<0 || percent>100)
            throw new IllegalArgumentException("Invalid discount percent");
        else
        this.price=this.price*(1-percent/100.0);
    }


}