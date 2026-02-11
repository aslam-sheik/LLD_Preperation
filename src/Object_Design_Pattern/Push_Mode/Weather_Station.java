package Object_Design_Pattern.Push_Mode;

import java.util.ArrayList;
import java.util.List;

public class Weather_Station implements Weather_Observable{

    private List<Weather_Observer> observers ;
    private Weather_Data weatherData;

    public Weather_Station(){
        this.observers = new ArrayList<>();
    }

    public void addObserver(Weather_Observer observer){
        observers.add(observer);
    }

    public void removeObserver(Weather_Observer observer){
        observers.remove(observer);
    }

    public void notifyObserver(){
        for(Weather_Observer obs : observers){
            obs.update(weatherData);
        }
    }

    public void SetWeatherReadind(float temperature, float humidity) {
        this.weatherData = new Weather_Data(temperature, humidity);
        notifyObserver();
    }

    public Weather_Data getWeatherData() {
        return weatherData;
    }
}
