package Object_Design_Pattern.Pull_Model;

public interface Observable {
    void addObserver(Observer o);
    void removeObserver(Observer o);
    Void notifyObserver();
    void setData(float temp, float humidity);
}
