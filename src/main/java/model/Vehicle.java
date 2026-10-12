package model;

public interface Vehicle {
    int getId();
    String getBrand();
    double getRepairCost();
    boolean costsMoreThan(double threshold);
}
