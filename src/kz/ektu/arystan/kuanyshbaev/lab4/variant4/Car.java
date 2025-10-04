package kz.ektu.arystan.kuanyshbaev.lab4.variant4;
public class Car {
    int id;
    String brand;
    String model;
    int year;

    public Car(int id, String brand, String model, int year) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public String getCarInfo() {
        return "ID: " + id + ", Brand: " + brand + ", Model: " + model + ", Year: " + year;
    }

    public String toString() {
        return getCarInfo();
    }
}
