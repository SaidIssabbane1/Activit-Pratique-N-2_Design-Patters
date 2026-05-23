package DP;

public abstract class Component {
    protected  String name;
    protected  int level=0;

    public Component(String name) {

        this.name = name;

    }
    public abstract void print();

    public String tbas(){
        String tabs="";
        for(int i=0;i<level;i++){
            tabs=tabs="\t";
        }
        return tabs;
    }
}
