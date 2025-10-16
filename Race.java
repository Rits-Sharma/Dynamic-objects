public class Race {
    public Car raceCar;
    public Race(Car raceCar) {
        this.raceCar = raceCar;
    }
    public void startRace() {
        System.out.println("Race Starts!");
        raceCar.run();
    }
}
