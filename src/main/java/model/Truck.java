package model;

public class Truck implements Vehicle{

    private final int id;
    private final String brand;
    private final double repairCost;
    private final double loadCapacityTons;

    public Truck(int id, String brand, double repairCost, double loadCapacityTons) {
        this.id = id;
        this.brand = brand;
        this.repairCost = repairCost;
        this.loadCapacityTons = loadCapacityTons;
    }

    @Override
    public int getId() {

        return id;
    }
    @Override
    public String getBrand() {

        return brand;
    }
    @Override
    public double getRepairCost() {

        return repairCost;
    }
    @Override
    public boolean costsMoreThan(double threshold)
    {
        return repairCost > threshold;
    }

    @Override
    public String toString() {
        return "Truck{id=" + id + ", brand=" + brand + ", loadCapacity=" + loadCapacityTons
                + "t, repairCost=" + repairCost + " RON}";
    }

}
