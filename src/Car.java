public class Car {
    private int id;
    private String make;
    private String model;
    private boolean isAvailable;
    private double pricePerDay;


    public Car(int id, String make, String model, double pricePerDay){
        this.id = id;
        this.make = make;
        this.model = model;
        this.pricePerDay = pricePerDay;
        this.isAvailable = true;
    }

    public int getCarId(){
        return id;
    }

    public String getCarMake(){
        return make;
    }

    public String getModel(){
        return model;
    }

    public double getPricePerDay(){
        return pricePerDay;
    }

    public boolean isCarAvailable(){
        return isAvailable;
    }

    public double calculatePrice(int rentDays){
        return rentDays * pricePerDay;
    }

    public void rentCar(){
        isAvailable = false;
    }

    public void returnCar(){
        isAvailable = true;
    }

}
