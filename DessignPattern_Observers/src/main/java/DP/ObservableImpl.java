package DP;

import java.util.ArrayList;
import java.util.List;


public class ObservableImpl implements Observable{

    private int state;
    private List<Observer> observers=new ArrayList<Observer>();
    @Override
    public void subscribe(Observer observer){

        observers.add(observer);
    }

    @Override
    public void unsubscribe(Observer o) {

        observers.remove(o);
    }

    @Override
    public void notifyObservers() {

        for(Observer observer:observers){
            observer.update(state);
        }

    }
    public void setState(int state){
        this.state=state;
        notifyObservers();
    }


}
