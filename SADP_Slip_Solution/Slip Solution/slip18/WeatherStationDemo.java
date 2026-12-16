import java.util.Observable;
import java.util.Observer;

// WeatherStation acts as Observable
class WeatherStation extends Observable
 {
    private float temperature;
    private float humidity;
    private float pressure;

    // Method to notify observers when measurements change
    public void measurementsChanged() 
    {
        setChanged();
        notifyObservers();
    }

    // Set new weather measurements
    public void setMeasurements(float temperature,  float humidity,                                     float pressure)
 {

        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;

        measurementsChanged();
  }

    // Getter methods
    public float getTemperature() {
        return temperature;
    }

    public float getHumidity() {
        return humidity;
    }

    public float getPressure() {
        return pressure;
    }
}

// Display class acts as Observer
class CurrentConditionsDisplay implements Observer {

    private float temperature;
    private float humidity;

    public CurrentConditionsDisplay(WeatherStation weatherStation) {
        weatherStation.addObserver(this);
    }

    // Called automatically when WeatherStation changes
    @Override
    public void update(Observable observable, Object arg) {

        WeatherStation weatherStation =
                (WeatherStation) observable;

        temperature = weatherStation.getTemperature();
        humidity = weatherStation.getHumidity();

        display();
    }

    public void display() {
        System.out.println("Current Weather Conditions");
        System.out.println("Temperature : " + temperature + " °C");
        System.out.println("Humidity    : " + humidity + " %");
        System.out.println();
    }
}

// Main class
public class WeatherStationDemo {

    public static void main(String[] args) {

        // Create Weather Station
        WeatherStation weatherStation = new WeatherStation();

        // Create Observer
        CurrentConditionsDisplay display =
                new CurrentConditionsDisplay(weatherStation);

        // Set weather measurements
        weatherStation.setMeasurements(25.5f, 65.0f, 1013.2f);

        weatherStation.setMeasurements(28.0f, 70.0f, 1010.5f);

        weatherStation.setMeasurements(30.5f, 75.0f, 1008.3f);
    }
}
