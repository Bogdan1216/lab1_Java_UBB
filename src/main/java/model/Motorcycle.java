package model;

public class Motorcycle implements Vehicle {
    private final int id;
    private final String brand;
    private final double repairCost;
    private final int engineCc;

    public Motorcycle(int id, String brand, double repairCost, int engineCc) {
        this.id = id;
        this.brand = brand;
        this.repairCost = repairCost;
        this.engineCc = engineCc;
    }

    @Override
    public int getId() {

        return id;
    }

    @Override
    public String getBrand()
    {
        return brand;
    }

    @Override
    public double getRepairCost()
    {
        return repairCost;
    }

    @Override
    public boolean costsMoreThan(double threshold)
    {
        return repairCost > threshold;
    }


    @Override
    public String toString() {
        return "Motorcycle{id=" + id + ", brand=" + brand + ", engine=" + engineCc
                + "cc, repairCost=" + repairCost + " RON}";
    }
}

