public class Main {
    public static void main (String[] args){
        CarRentalSystem carRentalSystem = new CarRentalSystem();


        Car car1 = new Car(001, "Toyota", "Camry", 60.0);
        Car car2 = new Car(002, "Honda", "Accord", 70.0);
        Car car3 = new Car(003, "Mahindra", "Thar", 150.0);

        carRentalSystem.addCar(car1);
        carRentalSystem.addCar(car2);
        carRentalSystem.addCar(car3);

        carRentalSystem.menu();
    }
}