package DP;

public interface Observable {
    void subscribe(DP.Observer o);
    void unsubscribe(Observer o);
    void notifyObservers();
}
