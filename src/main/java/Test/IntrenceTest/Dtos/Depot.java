package Test.IntrenceTest.Dtos;

import java.util.List;

public class Depot {
    private String id;
    private List<Vehicle> vehicles;

    public String getId() {
        return id;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }
}