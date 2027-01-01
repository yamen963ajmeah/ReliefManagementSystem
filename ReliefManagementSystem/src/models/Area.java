package models;

public class Area {
    private String name ;
    private String ID;
    private double x , y ;



    public Area (String name , String ID , double x , double y ){
        this.name = name;
        this.ID = ID ;
        this.x = x ;
        this.y = y ;
    }

    public void set_Area_name(String name ){
        this.name = name;
    }
    public void set_Area_ID(String ID ){
        this.ID = ID;
    }
    public void set_Area_coordinates(double x , double y){
        this.x=x;
        this.y=y;
    }

    public String get_Area_name(){
        return name ;
    }
    public String get_Area_ID(){
        return ID ;
    }
    public double get_Area_x(){
        return x;
    }
    public double get_Area_y(){
        return y;
    }
}
