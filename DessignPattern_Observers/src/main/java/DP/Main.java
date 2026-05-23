package DP;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ObservableImpl observable = new ObservableImpl();
        Observer obs1=new ObserverImpl1();
        Observer obs2=new ObserverImpl2();
        observable.subscribe(obs1);
        observable.subscribe(obs2);
        System.out.println("-----------------");
        observable.setState(14);
        System.out.println("-----------------");
        observable.setState(144);
        System.out.println("-----------------");
        observable.setState(22);
        System.out.println("-----------------");


}
}