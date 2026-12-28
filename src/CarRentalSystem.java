import java.util.ArrayList;

public class CarRentalSystem {
    private ArrayList<Car> cars;
    private ArrayList<Customer> customers;
    private ArrayList<Rental> rentals;

    public CarRentalSystem(){
        cars = new ArrayList<>();
        customers = new ArrayList<>();
        rentals = new ArrayList<>();
    }

    public void addCar(Car c){
        cars.add(c);
    }

    public void addCustomer(Customer c){
        customers.add(c);
    }

    public void rentCar(Car car, Customer customer, int days){
        if(car.isCarAvailable()){
            car.rentCar();
            rentals.add(new Rental(car, customer, days));
        }
        else{
            System.out.println("Sorry! Car is not available.");
        }
    }

    public void returnCar(Car car){
        

    }
}
