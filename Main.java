public static void main(String[] args){
    Car regularCar = new Car("Lada Largus", 150, 1260, 2012 );
    regularCar.to_garage();
    Car copyCar = new Car(regularCar);
    // System.out.println(copyCar.model);
    F1Car lamborghini = new F1Car("Temerario", 343, 1790,2025, 0, "Lamine Yamal", 1.12 );
    regularCar.start();
    lamborghini.start();
    Ferrari ferrari = new Ferrari("296 GTB", 330, 1470, 2021, 248, "Hamilton",
            6.58, "Tipo F163 BC",  11, 178.0f);
    System.out.println(ferrari.ValueOfFerrari(ferrari.model));
    System.out.println(ferrari.isEcoFriendly(150));
}
