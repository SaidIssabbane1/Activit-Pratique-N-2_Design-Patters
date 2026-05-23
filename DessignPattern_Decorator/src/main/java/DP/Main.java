package DP;

import DP.decorateur.Chocolat;
import DP.decorateur.DecorateurBoisson;
import DP.decorateur.Noisette;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Boisson boisson;
        boisson=new Expresso();
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());
        System.out.println("-------------------");
        boisson=new Chocolat(boisson);
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());
        boisson=new Noisette(boisson);
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());
        System.out.println("-------------------");


    }
}