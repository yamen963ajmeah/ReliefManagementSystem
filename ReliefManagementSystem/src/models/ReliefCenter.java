package models;

import java.util.List;
import java.util.ArrayList;

public class ReliefCenter {
    private String name;
    private String ID;
    private double x;
    private double y ;
    private int capacity;
    private List<Resource> resources;
    private List<Area> assignedAreas ;
    public ReliefCenter(String name,String ID , double x , double y , int capacity, List<Resource> resources ,List<Area> assignedAreas){
        this.name=name;
        this.ID=ID;
        this.x=x;
        this.y=y;
        this.capacity=capacity;
        if(resources != null ){
            this.resources=resources;
        }else{
            this.resources = new ArrayList<>();
        }
        if(assignedAreas != null ){
            this.assignedAreas = assignedAreas;
        }else{
            this.assignedAreas= new ArrayList<>();
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getID() {
        return ID;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }
    public void setResources(List<Resource> resources) {
        if (resources != null) {
            this.resources = resources;
        } else {
            this.resources = new ArrayList<>();
        }

    }

    public List<Resource> getResources() {
        return resources ;

    }
    public void setAssignedAreas(List<Area> assignedAreas) {
        if (assignedAreas != null) {
            this.assignedAreas = assignedAreas;
        } else {
            this.assignedAreas = new ArrayList<>();
        }

    }

    public List<Area> getAssignedAreas() {
        return assignedAreas ;

    }
}
