package controller;

import exception.RepositoryException;
import model.Vehicle;
import repository.VehicleRepository;

public class VehicleController {
    private VehicleRepository repository;

    //constructor
    public VehicleController(VehicleRepository repository){
        this.repository = repository;

    }

    public void addVehicle(Vehicle vehicle) throws RepositoryException {
        repository.add(vehicle);
    }

    public void removeVehicle(int id) throws RepositoryException {
        repository.remove(id);
    }

    public Vehicle[] getAllVehicles(){

        return repository.getAll();
    }


    public Vehicle[] getVehiclesWithCostAbove(double threshold) {
        Vehicle[] all = repository.getAll();
        int count = 0;
        for(Vehicle v : all) {
            if(v.costsMoreThan(threshold)){
                count++;
            }
        }

        Vehicle[] result = new Vehicle[count];
        int index = 0;
        for(Vehicle v : all) {
            if(v.costsMoreThan(threshold)){
                result[index++] = v;
            }
        }
        return result;
    }

}
