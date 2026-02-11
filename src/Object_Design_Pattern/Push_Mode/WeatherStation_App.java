package Object_Design_Pattern.Push_Mode;

public class WeatherStation_App {
    public static void main(String[] args) {

        Forecast_Display forecast_display = new Forecast_Display();
        Current_Condition_Display current_condition_display = new Current_Condition_Display();

        Weather_Observable observable = new Weather_Station();
        observable.addObserver(forecast_display);
        observable.addObserver(current_condition_display);
        observable.SetWeatherReadind(12,15);
        observable.removeObserver(forecast_display);


    }
}
