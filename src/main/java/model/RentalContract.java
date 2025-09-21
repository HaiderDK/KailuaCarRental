package model;

import java.time.LocalDateTime;

public class RentalContract {
    private Integer rentalId; // null until auto inserted
    private LocalDateTime fromDateTime;
    private LocalDateTime toDateTime;
    private int maxKmAllowed;
    private int startOdometerKm;
    private Integer endOdometerKm; // nullable
    private int customerId;
    private int carId;


    // constructor
    public RentalContract(Integer rentalId, LocalDateTime fromDateTime, LocalDateTime toDateTime,
                          int maxKmAllowed, int startOdometerKm, Integer endOdometerKm, int customerId, int carId) {
        this.rentalId = rentalId;
        this.fromDateTime = fromDateTime;
        this.toDateTime = toDateTime;
        this.maxKmAllowed = maxKmAllowed;
        this.startOdometerKm = startOdometerKm;
        this.endOdometerKm = endOdometerKm;
        this.customerId = customerId;
        this.carId = carId;
    }


    // getter
    public Integer getRentalId() {
        return rentalId;
    }

    public LocalDateTime getFromDateTime() {
        return fromDateTime;
    }

    public LocalDateTime getToDateTime() {
        return toDateTime;
    }

    public int getMaxKmAllowed() {
        return maxKmAllowed;
    }

    public int getStartOdometerKm() {
        return startOdometerKm;
    }

    public Integer getEndOdometerKm() {
        return endOdometerKm;
    }

    public int getCustomerId() {
        return customerId;
    }

    public int getCarId() {
        return carId;
    }


    @Override
    public String toString() {
        return String.format("#%d cust:%d car:%d from:%s to:%s max:%d start:%d end:%s",
                rentalId, customerId, carId, fromDateTime, toDateTime, maxKmAllowed, startOdometerKm,
                endOdometerKm == null ? "-" : endOdometerKm.toString());
    }
}
