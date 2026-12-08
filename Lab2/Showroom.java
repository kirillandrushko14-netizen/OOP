package carfactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Showroom {
    private String name;
    private Map<String, CarFactory> factories;
    private List<Car> soldCars;

    public Showroom(String name) {
        this.name = name;
        this.factories = new LinkedHashMap<>();
        this.soldCars = new ArrayList<>();
    }

    public void registerFactory(String carType, CarFactory factory) {
        factories.put(carType, factory);
    }

    public Car sellCar(String carType, String color) {
        CarFactory factory = factories.get(carType);
        if (factory == null) {
            throw new IllegalArgumentException("Неизвестный тип автомобиля: " + carType);
        }
        Car car = factory.orderCar(color);
        soldCars.add(car);
        return car;
    }

    public long calculateTotalSales() {
        long total = 0;
        for (Car car : soldCars) {
            total += car.calculatePrice();
        }
        return total;
    }

    public String buildCatalog() {
        StringBuilder catalog = new StringBuilder("Каталог салона «" + name + "»:");
        for (String carType : factories.keySet()) {
            catalog.append("\n - ").append(carType);
        }
        return catalog.toString();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<String, CarFactory> getFactories() {
        return Collections.unmodifiableMap(factories);
    }

    public void setFactories(Map<String, CarFactory> factories) {
        this.factories = new LinkedHashMap<>(factories);
    }

    public List<Car> getSoldCars() {
        return Collections.unmodifiableList(soldCars);
    }

    public void setSoldCars(List<Car> soldCars) {
        this.soldCars = new ArrayList<>(soldCars);
    }
}
