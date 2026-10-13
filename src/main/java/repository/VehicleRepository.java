package repository;
import exception.RepositoryException;
import model.Vehicle;

public interface VehicleRepository {
    void add(Vehicle vehicle) throws RepositoryException;

    void remove(int id) throws RepositoryException;

    Vehicle[] getAll();

    int size();

}

