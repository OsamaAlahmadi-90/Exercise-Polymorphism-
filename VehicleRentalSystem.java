import java.util.ArrayList;
import java.util.Scanner;

public class VehicleRentalSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Vehicle> arrL = new ArrayList<>();


        int choice;
        do {
            System.out.println("\nVehicle Rental System (Choose 1-5)");
            System.out.println("1.Rent a Car");
            System.out.println("2.Rent a Bike");
            System.out.println("3.Rent a Truck");
            System.out.println("4.View Rented Vehicles");
            System.out.println("5.Exit");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter Car Model: ");
                    String cModel = input.nextLine();
                    System.out.println("Enter Rental Days: ");
                    int cDays = input.nextInt();
                    Car car = new Car(cModel, cDays);
                    car.displayDetails();
                    arrL.add(car);
                    break;
                case 2:
                    System.out.println("Enter Bike brand: ");
                    String bBrand = input.nextLine();
                    System.out.println("Enter Rental Hours: ");
                    int bHours = input.nextInt();
                    Bike bike = new Bike(bBrand, bHours);
                    bike.displayDetails();
                    arrL.add(bike);
                    break;
                case 3:
                    System.out.println("Enter Truck Type");
                    String tType = input.nextLine();
                    System.out.println("Enter Rental Weeks:");
                    int tWeeks = input.nextInt();
                    Truck truck = new Truck(tType, tWeeks);
                    truck.displayDetails();
                    arrL.add(truck);
                    break;
                case 4:
                    System.out.println("Rented Vehicles:");
                    for (Vehicle v : arrL) {
                        v.displayDetails();
                    }
                    break;
                case 5:
                    System.out.println("Thanks for using the Vehicle Rental System");
                    break;
                default:
                    System.out.println("Enter a number from 1-5");
                    break;
            }

        } while (choice != 5);

    }

}

interface Vehicle{
    public Double calculateRentalCost();
    public void displayDetails();
}

class Car implements Vehicle{
    private String model;
    private double days;
    private double DailyRental;

    public Car(String model, double days) {
        this.model = model;
        this.days = days;
        this.DailyRental = 50;
    }

    public double getDailyRental() {
        return DailyRental;
    }

    public void setDailyRental(double dailyRental) {
        this.DailyRental = dailyRental;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getDays() {
        return days;
    }

    public void setDays(double days) {
        this.days = days;
    }

    @Override
    public Double calculateRentalCost() {
        return DailyRental *days;
    }

    @Override
    public void displayDetails() {
        System.out.println("Car Model: " + model+ "\nDaily Rental rate: "+ DailyRental +"$"
                + "\nRental cost: " + calculateRentalCost()+"$");
    }
}

class Bike implements Vehicle {
    private String brand;
    private double hour;
    private double hourlyRental;

    public Bike(String brand, double hour) {
        this.brand = brand;
        this.hour = hour;
        hourlyRental = 10;
    }

    public double getHourlyRental() {
        return hourlyRental;
    }

    public void setHourlyRental(double hourlyRental) {
        this.hourlyRental = hourlyRental;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getHour() {
        return hour;
    }

    public void setHour(double hour) {
        this.hour = hour;
    }

    @Override
    public Double calculateRentalCost() {
        return hourlyRental* hour;
    }

    @Override
    public void displayDetails() {
        System.out.println("Bike Brand: " + brand+ "\nHourly Rental rate: "+ hourlyRental +"$"
                + "\nRental cost: " + calculateRentalCost()+"$" );
    }
}

class Truck implements Vehicle{
    private String type;
    private double week;
    private double weeklyRental;

    public Truck(String type, double week) {
        this.type = type;
        this.week = week;
        weeklyRental = 500;
    }

    public double getWeeklyRental() {
        return weeklyRental;
    }

    public void setWeeklyRental(double weeklyRental) {
        this.weeklyRental = weeklyRental;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getWeek() {
        return week;
    }

    public void setWeek(double week) {
        this.week = week;
    }

    @Override
    public Double calculateRentalCost() {
        return week * weeklyRental;
    }

    @Override
    public void displayDetails() {
        System.out.println("Truck Type: " + type+ "\nWeekly Rental rate: "+ weeklyRental +"$"
                + "\nRental cost: " + calculateRentalCost()+"$" );
    }
}




