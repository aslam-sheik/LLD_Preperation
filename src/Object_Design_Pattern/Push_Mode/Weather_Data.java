package Object_Design_Pattern.Push_Mode;

public class Weather_Data {
    private float temperature;
    private float humidity;

    public Weather_Data(float temperature, float humidity) {
        this.temperature = temperature;
        this.humidity = humidity;
    }
    public float getTemperature() {
        return temperature;
    }
    public float getHumidity() {
        return humidity;
    }
}
