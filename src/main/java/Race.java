import java.util.ArrayList;

public class Race {
    private String raceTitle;
    private ArrayList<Car> cars;
    private int raceTime;
    private int numberOfCars;

    public Race(String raceTitle, int raceTime, int numberOfCars) {
        this.raceTitle = raceTitle;
        this.raceTime = raceTime;
        this.numberOfCars = numberOfCars;
        this.cars = new ArrayList<>();
    }

    public int getRaceTime() {
        return raceTime;
    }

    public void setRaceTime(int raceTime) {
        this.raceTime = raceTime;
    }

    public int getNumberOfCars() {
        return numberOfCars;
    }

    public void setNumberOfCars(int numberOfCars) {
        this.numberOfCars = numberOfCars;
    }

    public String getRaceTitle() {
        return raceTitle;
    }

    public void setRaceTitle(String raceTitle) {
        this.raceTitle = raceTitle;
    }

    public ArrayList<Car> getCars() {
        return cars;
    }

    public void setCars(ArrayList<Car> cars) {
        this.cars = cars;
    }

    public Car calculateFastestCar() {
        int maxSpeed = 0;
        Car fastestCar = null;

        for (Car car : cars) {
            if (car.getSpeed() > maxSpeed) {
                maxSpeed = car.getSpeed();
                fastestCar = car;
            }
        }
        return fastestCar;
    }
}
