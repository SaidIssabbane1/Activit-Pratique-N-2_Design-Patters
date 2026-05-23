package DP.decorateur;

import DP.Boisson;

public class Noisette extends DecorateurBoisson {

    public Noisette(Boisson boisson) {
        super(boisson);
    }

    @Override
    public double cout(){
        return boisson.cout()+1.9;
    }

    @Override
    public String getDescription(){
        return boisson.getDescription()+ "Au Noisette";
    }
}
