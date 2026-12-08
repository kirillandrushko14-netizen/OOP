package carfactory;

public final class Main {
    private static final String SHOWROOM_NAME = "АвтоМир";
    private static final String COLOR_BLACK = "чёрный";
    private static final String COLOR_RED = "красный";

    private Main() {
    }

    public static void main(String[] args) {
        Showroom showroom = new Showroom(SHOWROOM_NAME);
        fillShowroom(showroom);
        System.out.println(showroom.buildCatalog());
        sellAll(showroom);
        printReport(showroom);
    }

    private static void fillShowroom(Showroom showroom) {
        showroom.registerFactory("Седан", new SedanFactory("Камри-Моторс", "Япония"));
        showroom.registerFactory("Спорткар", new SportCarFactory("Штутгарт-Спорт", "Германия"));
        showroom.registerFactory("Электромобиль", new ElectricCarFactory("Гигафабрика", "США"));
        showroom.registerFactory("Грузовик", new TruckFactory("Мюнхен-Трак", "Германия"));
    }

    private static void sellAll(Showroom showroom) {
        for (String carType : showroom.getFactories().keySet()) {
            String color = carType.equals("Грузовик") ? COLOR_RED : COLOR_BLACK;
            System.out.println(showroom.sellCar(carType, color).describe());
        }
    }

    private static void printReport(Showroom showroom) {
        for (CarFactory factory : showroom.getFactories().values()) {
            System.out.println(factory.getProductionReport());
        }
        System.out.println("Выручка салона: " + showroom.calculateTotalSales());
    }
}
