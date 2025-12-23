public class Car {
    private final String type;
    private final String model;
    private final String brand;
    private boolean booked;

    public Car(String type, String model, String brand) {
        this.type = type;
        this.model = model;
        this.brand = brand;
        this.booked = false;
    }

    public String getType() {
        return type;
    }
    public String getModel() {
        return model;
    }

    public String getBrand() {
        return brand;
    }

    public String getDisplayName() {
        return String.format("%s %s", brand, model);
    }

    public boolean isBooked() {
        return booked;
    }

    public String reserve() {
        if (booked) {
            throw new IllegalStateException("Car is already booked");
        }
        this.booked = true;
    }
}
