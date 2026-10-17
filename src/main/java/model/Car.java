package model;

public class Car implements Vehicle {
    private final int id;
    private final String brand;
    private final double repairCost;
    private final int numberOfDoors;

    public Car(int id,String brand,double repairCost,int numberOfDoors) {
        this.id = id;
        this.brand = brand;
        this.repairCost = repairCost;
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public int getId(){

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
        return "Car{id=" + id + ", brand=" + brand + ", doors=" + numberOfDoors
                + ", repairCost=" + repairCost + " RON}";
    }


}
