package DP.decorateur;

import DP.Boisson;

public class Caramel extends DecorateurBoisson{

    public Caramel(Boisson boisson){
        super(boisson);
    }
    @Override
    public double cout(){
        return boisson.cout()+1.9;
    }
    @Override
    public String getDescription(){
        return boisson.getDescription()+ "Au Caramel";
    }
}
