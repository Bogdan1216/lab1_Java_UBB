package repository;

import exception.RepositoryException;
import model.Vehicle;


public class ArrayVehicleRepository implements VehicleRepository {
    private final Vehicle[] vehicles;
    private int size;

    public ArrayVehicleRepository(int capacity) {
        if(capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }
        this.vehicles = new Vehicle[capacity];
        this.size = 0;

    }

    @Override
    public void add(Vehicle vehicle) throws RepositoryException {
        if (vehicle == null) {
            throw new RepositoryException("Vehicle cannot be null");
        }
        if (size == vehicles.length) {
            throw new RepositoryException("Repository is full");
        }
        if (indexOf(vehicle.getId()) != -1) {
            throw new RepositoryException("A vehicle with id " + vehicle.getId() + " already exists.");
        }
        vehicles[size++] = vehicle;
    }

    @Override
    public void remove(int id) throws RepositoryException {
        int index = indexOf(id);
        if (index == -1){
            throw new RepositoryException("Vehicle not found");
        }
        for(int i = index; i< size -1; i++){
            vehicles[i] = vehicles[i+1];
        }
        vehicles[--size] = null;
    }

    @Override
    public Vehicle[] getAll() {
        Vehicle[] copy = new Vehicle[size];
        for(int i=0; i < size; i++){
            copy[i] = vehicles[i];
        }
        return copy;
    }

    @Override
    public int size() {

        return size;
    }

    private int indexOf(int id) {
        for(int i = 0; i < size; i++){
            if(vehicles[i].getId() == id){
                return i;
            }
        }
        return -1;
    }
}