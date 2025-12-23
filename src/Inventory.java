import java.util.List;

public class Inventory {
    List<Car> carList;

    public Inventory(List<Car> cars) {
        this.carList = cars;
    }

    public List<Car> getCars() {
        return carList;
    }
}
