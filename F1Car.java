public class F1Car extends Car{
    protected int count_of_win_in_F1;
    protected String name_of_racer;
    protected double record_time;

    public F1Car(String model, int maxSpeed, int weight, int yearofManufacture, int count_of_win_in_F1, String name_of_racer,double record_time){
        super(model,maxSpeed,weight,yearofManufacture);
        this.count_of_win_in_F1 = count_of_win_in_F1;
        this.name_of_racer = name_of_racer;
        this.record_time = record_time;
    }
    //Конструктор для клонирования
    public F1Car(F1Car f1Car){
        super(f1Car);
        count_of_win_in_F1 = f1Car.count_of_win_in_F1;
        name_of_racer = f1Car.name_of_racer;
        record_time = f1Car.record_time;
    }
    public int getCountOfWinInF1() {
        return count_of_win_in_F1;
    }

    public void setCountOfWinInF1(int count_of_win_in_F1) {
        this.count_of_win_in_F1 = count_of_win_in_F1;
    }

    public String getNameOfRacer() {
        return name_of_racer;
    }

    public void setNameOfRacer(String name_of_racer) {
        this.name_of_racer = name_of_racer;
    }

    public double getRecordTime() {
        return record_time;
    }
    public void setRecordTime(double record_time) {
        this.record_time = record_time;
    }
    public void pitStop(){
        System.out.println("Pit-stop! Changing a wheel!");
    }
    public void finish(){
        System.out.println("F1car is finished!");
    }
    public void car_is_broken(){
    System.out.println("F1car is broken!WARNING!");
    }
    @Override
    public void start(){
        System.out.println(model + " The car bursts in at breakneck speed!");
    }
}
