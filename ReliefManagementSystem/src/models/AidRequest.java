package models;
import java.util.ArrayList;
import java.util.List;
public class AidRequest {
    private String requestID;
    private String AreaID;
    private int priority;
    private int beneficiaries;
    private List<Resource> resources;

    public AidRequest(String requestID, Area area, int priority, int beneficiaries, List<Resource> resources) {
        this.requestID = requestID;
        this.priority = priority;
        this.beneficiaries = beneficiaries;
        if (area != null && area.get_Area_ID() != null) {
            this.AreaID = area.get_Area_ID();
        } else {
            System.out.println("you should enter AreaID from class Area");
            this.AreaID = " ";
        }


        if (resources != null) {
            this.resources = resources;
        } else {
            this.resources = new ArrayList<>();
        }

    }


    public void setRequestID(String requestID) {
        this.requestID = requestID;
    }

    public String get_requestID() {
        return requestID;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getPriority() {
        return priority;
    }

    public void setBeneficiaries(int beneficiaries) {
        this.beneficiaries = beneficiaries;
    }

    public int getBeneficiaries() {
        return beneficiaries;
    }

    public void setAreaID(Area area) {
        if (area != null && area.get_Area_ID() != null) {
            AreaID = area.get_Area_ID();
        } else {
            System.out.println("you should enter AreaID from class Area");
            this.AreaID = " ";
        }
    }

    public String getAreaID() {
        return AreaID;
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
}
