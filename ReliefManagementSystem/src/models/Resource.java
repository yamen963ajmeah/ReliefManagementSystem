package models;

public class Resource {
    private String name ;
    private String type ;
    private int  quantity;

    public Resource(String name,String type ,int quantity){
        this.name=name;
        this.type=type;
        this.quantity=quantity;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

}
