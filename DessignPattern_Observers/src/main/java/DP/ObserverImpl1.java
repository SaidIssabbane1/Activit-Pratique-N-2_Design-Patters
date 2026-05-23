package DP;

public class ObserverImpl1 implements Observer {
    @Override
    public void update(int state) {

        System.out.println("ObserverImpl1");
        double tendendy=Math.sqrt(state)*Math.cos(state);
        System.out.println("tendendy="+tendendy);
        System.out.println("ObserverImpl1");
    }
}
