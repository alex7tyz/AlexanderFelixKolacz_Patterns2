package Observer;

public class ConsoleDisplay implements TemperatureObserver {
    public void onTemperatureChanged(double temp) {
        System.out.println("Display: temperatura = " + temp);
    }
}