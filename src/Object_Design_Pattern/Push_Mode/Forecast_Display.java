package Object_Design_Pattern.Push_Mode;

public class Forecast_Display implements Weather_Observer {

    private String news;

    @Override
    public void update(Weather_Data data) {
        System.out.println("current Display"+data.getHumidity());
    }
}
