package Object_Design_Pattern.Push_Mode;

public interface Weather_Observable {
    void addObserver(Weather_Observer o);
    void removeObserver(Weather_Observer o);
    void notifyObserver();
    void SetWeatherReadind(float temperature, float humidity);

}
