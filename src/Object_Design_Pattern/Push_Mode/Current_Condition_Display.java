package Object_Design_Pattern.Push_Mode;


public class Current_Condition_Display implements Weather_Observer {

    @Override
    public void update(Weather_Data data) {
        System.out.println("Current Condition Display" + data.getHumidity());
    }
}
