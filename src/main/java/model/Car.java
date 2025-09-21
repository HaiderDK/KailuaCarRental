package model;

public class Car {
    private Integer carId;
    private String brand;
    private String model;
    private String fuelType;
    private String registrationNumber;
    private int firstRegistrationYear;
    private short firstRegistrationMonth;
    private int odometer;
    private int carCategoryId;


    // constructor
    public Car(Integer carId, String brand, String model, String fuelType, String registrationNumber,
               int firstRegistrationYear, short firstRegistrationMonth, int odometer, int carCategoryId) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
        this.registrationNumber = registrationNumber;
        this.firstRegistrationYear = firstRegistrationYear;
        this.firstRegistrationMonth = firstRegistrationMonth;
        this.odometer = odometer;
        this.carCategoryId = carCategoryId;
    }


    // getter
    public Integer getCarId() {
        return carId;
    }


    @Override
    public String toString() {
        return String.format("#%d %s %s (%s) reg:%s %d/%d odo:%dkm car:%d",
                carId, brand, model, fuelType, registrationNumber,
                firstRegistrationMonth, firstRegistrationYear, odometer, carCategoryId);
    }
}
