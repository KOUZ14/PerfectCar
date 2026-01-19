package com.perfectcar.car;
import java.time.Year;


public class Car {
    private final int id;
    private final String make;
    private final String model;
    private final String trim;
    private final int year;
    private final double price;
    private final BodyType bodyType;
    private final DriveTrain driveTrain;
    private final int mpgCombined;
    private final int hp;
    private final double acceleration;
    private final int curbWeightLbs;

    public Car(int id,
               String make,
               String model,
               String trim,
               int year,
               double price,
               BodyType bodyType,
               DriveTrain driveTrain,
               int mpgCombined,
               int hp,
               double acceleration,
               int curbWeightLbs){
        if (id <= 0) throw new IllegalArgumentException("id required");
        if (make == null || make.isBlank()) throw new IllegalArgumentException("make required");
        if (model == null || model.isBlank()) throw new IllegalArgumentException("model required");
        if (trim == null) trim = ""; // allow empty trim
        int currentYear = Year.now().getValue();
        if (year < 1990 || year > currentYear + 1) throw new IllegalArgumentException("year out of range");
        if (price <= 0) throw new IllegalArgumentException("price must be > 0");
        if (bodyType == null) throw new IllegalArgumentException("bodyType required");
        if (driveTrain == null) throw new IllegalArgumentException("drivetrain required");
        if (mpgCombined <= 0) throw new IllegalArgumentException("mpgCombined must be > 0");
        if (hp <= 0) throw new IllegalArgumentException("horsepower must be > 0");
        if (acceleration <= 0) throw new IllegalArgumentException("acceleration must be > 0");
        if (curbWeightLbs <= 0) throw new IllegalArgumentException("curbWeightLbs must be > 0");

        this.id = id;
        this.make = make;
        this.model = model;
        this.trim = trim;
        this.year = year;
        this.price = price;
        this.bodyType = bodyType;
        this.driveTrain = driveTrain;
        this.mpgCombined = mpgCombined;
        this.hp = hp;
        this.acceleration = acceleration;
        this.curbWeightLbs = curbWeightLbs;

    }
    public int getId() { return id; }
    public String getMake() { return make; }
    public String getModel() { return model; }
    public String getTrim() { return trim; }
    public int getYear() { return year; }
    public double getPrice() { return price; }
    public BodyType getBodyType() { return bodyType; }
    public DriveTrain getDrivetrain() { return driveTrain; }
    public int getMpgCombined() { return mpgCombined; }
    public int getHP() { return hp; }
    public double getAcceleration() { return acceleration; }
    public int getCurbWeightLbs() { return curbWeightLbs; }

    public double powerToWeightHpPerLb() {
        return (double) hp / (double) curbWeightLbs;
    }

    @Override
    public String toString() {
        return year + " " + make + " " + model + (trim.isBlank() ? "" : " " + trim)
                + " | $" + price
                + " | " + driveTrain
                + " | " + mpgCombined + " mpg"
                + " | " + hp + " hp"
                + " | 0-60 " + acceleration + "s";
    }
}
