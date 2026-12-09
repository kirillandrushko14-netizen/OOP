import delivery.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Clock clock = new Clock();
        Warehouse warehouse = new Warehouse(new Point(1, 1), clock);
        DeliveryService service = new DeliveryService(clock, warehouse);

        Product milk = new Product("Молоко"), bread = new Product("Хлеб"), apple = new Product("Яблоко");
        Stock supplierStock = new Stock();
        supplierStock.add(milk, 10);
        supplierStock.add(bread, 5);
        Supplier supplier = new Supplier("Поставщик", supplierStock);

        warehouse.orderSupplier(supplier, List.of(new OrderItem(milk, 20), new OrderItem(bread, 3)));
        assert warehouse.getStock(milk) == 10 && warehouse.getStock(bread) == 3;

        Picker picker = new Picker("Петя", clock);
        Courier courier = new Courier("Вася", clock);
        warehouse.assignShift(picker, 8);
        warehouse.assignShift(courier, 8);

        User user = service.registerUser("Аня", 4, 5);
        assert throwsIllegalArgument(() -> service.registerUser("Хакер", 0, 101));
        User stranger = new DeliveryService(clock, warehouse).registerUser("Чужой", 2, 2);
        assert throwsIllegalState(() -> service.submit(stranger.makeOrder().add(milk, 1)));

        Order o1 = user.makeOrder().add(milk, 2).add(bread, 1).add(apple, 1);
        service.submit(o1);
        assert o1.getStatus() == OrderStatus.ACCEPTED && o1.getItems().size() == 2;
        assert o1.getPicking().getEnd() == 90;
        assert o1.getTrip().getDeliveredAt() == 90 + 60 + 150 + 60;
        assert o1.getTrip().getReturnedAt() == 360 + 150;
        assert warehouse.getStock(milk) == 8 && warehouse.getStock(bread) == 2;
        assert throwsIllegalState(() -> o1.add(milk, 1));

        service.advance(100);
        Order o2 = service.submit(user.makeOrder().add(milk, 1));
        assert o2.getStatus() == OrderStatus.REJECTED && warehouse.getStock(milk) == 8;

        service.advance(400);
        assert o1.getStatus() == OrderStatus.DELIVERED;
        Order o3 = service.submit(user.makeOrder().add(milk, 1));
        assert o3.getStatus() == OrderStatus.ACCEPTED && o3.getTrip().getDeliveredAt() == 545 + 270;

        assert courier.getBalance() == 0;
        service.advance(8 * 3600 - 500);
        assert courier.getBalance() == 2400 && picker.getBalance() == 2400;
        assert o3.getStatus() == OrderStatus.DELIVERED;

        warehouse.assignShift(courier, 2);
        assert throwsIllegalState(() -> warehouse.assignShift(courier, 1));

        System.out.println("Все проверки пройдены");
    }

    private static boolean throwsIllegalState(Runnable r) {
        try { r.run(); return false; } catch (IllegalStateException e) { return true; }
    }

    private static boolean throwsIllegalArgument(Runnable r) {
        try { r.run(); return false; } catch (IllegalArgumentException e) { return true; }
    }
}
