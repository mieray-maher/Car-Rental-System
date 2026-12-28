import java.util.ArrayList;
import java.util.Scanner;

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
        boolean found = false;
        for(Rental r : rentals){
            if(r.getCar() == car){
                found = true;
                car.rentCar();
                rentals.remove(r);
                break;
            }
        }
        if(!found){
            System.out.println("Car not found.");
        }
    }

    public void menu(){
        Scanner input = new Scanner(System.in);
        int choice;
            System.out.println("Welcome to Car Rental System");
        do{
            System.out.println("Choose from options: ");
            System.out.println("1. Rent a car.");
            System.out.println("2. Return a Car.");
            System.out.println("3. Exit.");

            choice = input.nextInt();
            input.nextLine();

            if(choice == 1){
                System.out.println("Renting a car!");
                System.out.print("Enter your name: ");

                String name = input.next();

                System.out.println("Here are the available cars: ");
                for(Car car : cars){
                    if(car.isCarAvailable()){
                        System.out.println("Car Id : " + car.getCarId());
                        System.out.println("Car make : " + car.getCarMake());
                        System.out.println("Car model : " + car.getModel());
                        System.out.println("------------");
                    }
                }

                System.out.println("Enter the car Id you want to rent : ");
                int id = input.nextInt();

                Car selectedCar = null;
                for(Car car : cars){
                    if(car.getCarId() == id){
                        selectedCar = car;
                    }
                }

                if(selectedCar == null){
                    System.out.println("Invalid Car Selection!");
                }
                else{
                    System.out.println("Enter the number of days for rental : ");
                    int days = input.nextInt();

                    Customer customer = new Customer(customers.size() + 1, name);
                    addCustomer(customer);


                    double price = selectedCar.calculatePrice(days);
                    System.out.println("Rental Information");
                    System.out.println("Customer Id : " + customer.getId());
                    System.out.println("Cusotmer Name : " + customer.getName());
                    System.out.println("Car : " + selectedCar.getCarMake() + "-" +
                                selectedCar.getModel());
                    System.out.println("Rental days : " + days);
                    System.out.println("Total Price : "+ price);

                    System.out.println("Confirm Rental? (Y/N)");
                    char confirm = input.next().charAt(0);

                    if (confirm == 'Y' || confirm == 'y'){
                        rentCar(selectedCar, customer, days);
                        System.out.println("Successful Rental");
                    }
                    else{
                        System.out.println("Rental Canceled");
                    }
                }
            }
            else if(choice == 2){
                System.out.println("Returning a car!");
                System.out.println("Enter the car Id you want to return: ");
                int id = input.nextInt();

                Car car = null;
                for(Car c : cars){
                    if(c.getCarId() == id && !c.isCarAvailable()){
                        car = c;
                    }
                }

                if(car == null){
                    System.out.println("Invalid Car Id or car is not rented");
                }
                else{
                    boolean returned = false;
                    for(Rental r : rentals){
                        if(r.getCar() == car){
                            returnCar(car);
                            returned = true;
                            break;
                        }
                    }

                    if(returned){
                        System.out.println("Car returned successfully!");
                    }
                    else{
                        System.out.println("Car was not returned");
                    }
                }
            }
            else if(choice == 3){
                break;
            }
            else{
                System.out.println("Invalid choice!");
            }
        }while(choice != 3);
    }
}
