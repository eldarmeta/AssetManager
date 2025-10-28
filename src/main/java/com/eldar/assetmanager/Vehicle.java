package com.eldar.assetmanager;

import java.time.LocalDate;

public class Vehicle extends  Asset {

    private String makeModel;
    private int year;
    private int odometer;


    public Vehicle(String description, String dateAcquired,
                   double originalCost, String makeModel, int year, int odometer) {
        super(description, dateAcquired, originalCost);
        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    public String getMakeModel() {
        return makeModel;
    }
    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }

    public int getOdometer() {
        return odometer;
    }
    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

    public  double getValue() {
        int currentYear = LocalDate.now().getYear();
        int age = Math.max(0, currentYear - year);

        if (age > 10) {
            return applyMileageAdjustment(1000.0);
        }

        double value = getOriginalCost();

        for (int i = 1; i <= age; i++) {
            double rate;
            if (i <= 3) {
                rate = 0.03;
            } else if (i <= 6) {
                rate = 0.06;
            } else {
                rate = 0.08;
            }
            value *= (1.0 - rate);
        }

        return applyMileageAdjustment(value);
    }

    private double applyMileageAdjustment(double baseValue) {
        boolean isHondaOrToyota =
                makeModel != null &&
                        makeModel.toLowerCase().matches(".*(honda|toyota).*");

        if (odometer > 100_000 && !isHondaOrToyota) {
            baseValue *= 0.75;
        }
        return baseValue;
    }
}
