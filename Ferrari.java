public class Ferrari extends F1Car{
    private String engine;
    private int fuel_consumption;
    private float CO2_emission;
    public Ferrari(String model, int maxSpeed, int weight, int yearofManufacture, int count_of_win_in_F1, String name_of_racer, double record_time,
                   String engine, int fuel_consumption, float CO2_emission) {
        super(model, maxSpeed, weight, yearofManufacture, count_of_win_in_F1, name_of_racer, record_time);
        this.CO2_emission = CO2_emission;
        this.engine = engine;
        this.fuel_consumption = fuel_consumption;
    }
    public Ferrari(Ferrari ferrari) {
        super(ferrari);
        CO2_emission = ferrari.CO2_emission;
        engine = ferrari.engine;
        fuel_consumption = ferrari.fuel_consumption;
    }
    public String getEngine() {
        return engine;
    }
    public void setEngine(String engine) {
        this.engine = engine;
    }

    public int getFuelConsumption() {
        return fuel_consumption;
    }
    public void setFuelConsumption(int fuel_consumption) {
        this.fuel_consumption = fuel_consumption;
    }

    public float getCO2Emission() {
        return CO2_emission;
    }
    public void setCO2Emission(float CO2_emission) {
        this.CO2_emission = CO2_emission;
    }
    public void Corner_entry(){
        System.out.println("Ferrari snaps into the corner!");
    }
    public int ValueOfFerrari(String model){
        if (model.equals("Amalfi")) {
            return 266810;
        }
        else if (model.equals("296 GTB")) {
            return 338250;
        }
        else if (model.equals("Purosangue")) {
            return 423700;
        }
        else if (model.equals("12Cilindri")) {
            return 465994;
        }
        else if (model.equals("Luce")) {
            return 640000;
        }
        return -1;
    }
    public boolean isEcoFriendly(float Limit) {
        return this.CO2_emission <= Limit;
    }
    @Override
    public void car_is_broken(){
        System.out.println("Impossible");
    }
}
