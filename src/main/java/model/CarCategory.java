package model;

public class CarCategory {
    private Integer carCategoryId;
    private String carType;
    private String description;


    // constructor
    public CarCategory(Integer id, String carType, String description) {
        this.carCategoryId = id;
        this.carType = carType;
        this.description = description;
    }

    // getters
    public Integer getCarCategoryId() {
        return carCategoryId;
    }

    public String getCarType() {
        return carType;
    }

    public String getDescription() {
        return description;
    }


    @Override
    public String toString() {
        return String.format("#%d %s — %s", carCategoryId, carType, description);
    }
}
