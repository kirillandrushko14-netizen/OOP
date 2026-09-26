public class Car {
     protected String model;
     protected int maxSpeed;
     protected int weight;
     protected int yearOfManufacture;

     //Конструтор
     public Car(String model, int maxspeed, int weight, int yearOfManufacture){
         this.model = model;
         this.maxSpeed = maxspeed;
         this.weight = weight;
         this.yearOfManufacture = yearOfManufacture;
         System.out.println("Model: " + model);
         System.out.println("Max speed:" + maxspeed);
         System.out.println("Weight: " + weight);
         System.out.println("Year of manufacture: " + yearOfManufacture);
     }
     //Конструтор для клонирования
    public Car(Car car){
         model = car.model;
         maxSpeed = car.maxSpeed;
         weight = car.weight;
         yearOfManufacture = car.yearOfManufacture;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }
    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public int getWeight() {
        return weight;
    }
    public void setWeight(int weight) {
        this.weight = weight;
    }

    public int getYearOfManufacture() {
        return yearOfManufacture;
    }
    public void setYearOfManufacture(int yearOfManufacture) {
        this.yearOfManufacture = yearOfManufacture;
    }
     public void start(){
         System.out.println(model + " get started!");
     }
     public void brake(){
         System.out.println(model + " brake!");
     }
     public void to_garage(){
         System.out.println(model + " to garage!");
     }
}
