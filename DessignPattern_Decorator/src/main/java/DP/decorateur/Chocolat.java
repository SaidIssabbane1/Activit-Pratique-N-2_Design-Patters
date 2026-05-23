package DP.decorateur;

import DP.Boisson;

public class Chocolat extends DecorateurBoisson{

    public Chocolat(Boisson boisson ) {
        super(boisson);
    }

    @Override
    public double cout() {
        return boisson.cout()+10;
    }

    @Override
    public String getDescription(){
        return boisson.getDescription()+ "Au Chocolat";
    }
}
