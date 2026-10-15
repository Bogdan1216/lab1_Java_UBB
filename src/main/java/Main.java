import controller.VehicleController;
import repository.ArrayVehicleRepository;
import repository.VehicleRepository;
import view.ConsoleView;

public class Main {
    public static void main(String[] args) {
        VehicleRepository repository = new ArrayVehicleRepository(10);
        VehicleController controller = new VehicleController(repository);
        ConsoleView view = new ConsoleView(controller);

        view.loadSampleData();
        view.run();
    }
}