import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RentalSystem {
    private Map<String, Vehicle> availableVehicles;
    private Map<String, Vehicle> rentedVehicles;

    public RentalSystem() {
        availableVehicles = new HashMap<>();
        rentedVehicles = new HashMap<>();
    }

    public void addVehicle(Vehicle vehicle) {
        availableVehicles.put(createVehicleKey(vehicle.getMake(), vehicle.getModel()), vehicle);
    }

    public Map<String, Vehicle> getAvailableVehicles() {
        return availableVehicles;
    }

    public Map<String, Vehicle> getRentedVehicles() {
        return rentedVehicles;
    }

    public void rentVehicle(Vehicle vehicle) {
        String key = createVehicleKey(vehicle.getMake(), vehicle.getModel());
        if (availableVehicles.containsKey(key)) {
            availableVehicles.remove(key);
            rentedVehicles.put(key, vehicle);
        }
    }

    public void returnVehicle(Vehicle vehicle) {
        String key = createVehicleKey(vehicle.getMake(), vehicle.getModel());
        if (rentedVehicles.containsKey(key)) {
            rentedVehicles.remove(key);
            availableVehicles.put(key, vehicle);
        }
    }

    public void displayRentalInfo() {
        System.out.println("Available vehicles: ");
        for (Vehicle av : availableVehicles.values()) {
            av.displayInfo();
            System.out.println();
        }

        System.out.println("Rented vehicles: ");
        for (Vehicle rv : rentedVehicles.values()) {
            rv.displayInfo();
            System.out.println();
        }
    }

    public double calculateRentalCost(Vehicle vehicle, int rentalDuration) {
        double rentalRate = vehicle.getRentalRate();
        return rentalRate * rentalDuration;
    }

    public Vehicle findAvailableVehicle(String make, String model) {
        String key = createVehicleKey(make, model);
        return availableVehicles.get(key);
    }

    public Vehicle findRentedVehicle(String make, String model) {
        String key = createVehicleKey(make, model);
        return rentedVehicles.get(key);
    }

    private String createVehicleKey(String make, String model) {
        return make + " " + model;
    }

    public void sortAvailableVehiclesByRentalRate() {
        List<Vehicle> vehicleList = new ArrayList<>(availableVehicles.values());
        quickSort(vehicleList, 0, vehicleList.size() - 1);
        availableVehicles.clear();

        for (Vehicle vehicle : vehicleList) {
            availableVehicles.put(createVehicleKey(vehicle.getMake(), vehicle.getModel()), vehicle);
        }
    }

    private void quickSort(List<Vehicle> vehicles, int low, int high) {
        if (low < high) {
            int partitionIndex = partition(vehicles, low, high);
            quickSort(vehicles, low, partitionIndex - 1);
            quickSort(vehicles, partitionIndex + 1, high);
        }
    }

    private int partition(List<Vehicle> vehicles, int low, int high) {
        double pivot = vehicles.get(high).getRentalRate();
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (vehicles.get(j).getRentalRate() < pivot) {
                i++;
                swap(vehicles, i, j);
            }
        }

        swap(vehicles, i + 1, high);
        return i + 1;
    }

    private void swap(List<Vehicle> vehicles, int i, int j) {
        Vehicle temp = vehicles.get(i);
        vehicles.set(i, vehicles.get(j));
        vehicles.set(j, temp);
    }
    
}
