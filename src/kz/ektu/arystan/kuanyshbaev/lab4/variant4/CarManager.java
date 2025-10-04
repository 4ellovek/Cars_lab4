package kz.ektu.arystan.kuanyshbaev.lab4.variant4;

public class CarManager {
    public static void main(String[] args) {
        Car[] cars = new Car[3];
        cars[0] = new Car(1, "Toyota", "Camry", 2018);
        cars[1] = new Car(2, "BMW", "X5", 2020);
        cars[2] = new Car(3, "Lada", "Vesta", 2015);

        System.out.println("All cars:");
        for (Car c : cars) {
            System.out.println(c);
        }
        System.out.println();

        Car found = findCarByBrand(cars, "BMW");
        System.out.println("Search by brand 'BMW':");
        if (found != null) System.out.println(found);
        else System.out.println("No car with that brand");

        System.out.println();

        System.out.println("Cars from 2016 to 2020:");
        Car[] range = getCarsByYearRange(cars, 2016, 2020);
        for (Car c : range) {
            System.out.println(c);
        }
        System.out.println();

        System.out.println("After sorting by year:");
        sortCarsByYear(cars);
        for (Car c : cars) {
            System.out.println(c);
        }
    }
    public static Car findCarByBrand(Car[] cars, String brand) {
        if (brand == null) return null;
        for (Car c : cars) {
            if (c.brand.equalsIgnoreCase(brand)) {
                return c;
            }
        }
        return null;
    }
    public static Car[] getCarsByYearRange(Car[] cars, int startYear, int endYear) {
        int count = 0;
        for (Car c : cars) {
            if (c.year >= startYear && c.year <= endYear) count++;
        }
        Car[] res = new Car[count];
        int idx = 0;
        for (Car c : cars) {
            if (c.year >= startYear && c.year <= endYear) {
                res[idx++] = c;
            }
        }
        return res;
    }
    public static void sortCarsByYear(Car[] cars) {
        for (int i = 0; i < cars.length - 1; i++) {
            for (int j = 0; j < cars.length - 1 - i; j++) {
                if (cars[j].year > cars[j + 1].year) {
                    Car tmp = cars[j];
                    cars[j] = cars[j + 1];
                    cars[j + 1] = tmp;
                }
            }
        }
    }
}
