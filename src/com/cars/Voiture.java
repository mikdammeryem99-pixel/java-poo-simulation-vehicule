package com.cars;

public class Voiture {
    private String marque;
    private String model;
    private int annee;
    private int vitesse;
    //--------Constructeur-------
    public Voiture(String mrq,String mdl, int a){
        this.marque=mrq;
        this.model=mdl;
        this.annee=a;
        this.vitesse=0;
    }
    //------Methode accelerer-----------
    public int accelerer(){
        vitesse+=100;
        return vitesse;
    }
    //---------------frener---------------
    public int freiner(){
        vitesse -= 10;
        vitesse =(vitesse<0) ?0 : vitesse;
        return vitesse;
    }
    public void afficherDetail(){
        System.out.println("Marque : "+ marque);
        System.out.println("Model : "+ model);
        System.out.println("Année : "+ annee);
        System.out.println("Vitesse : "+ vitesse);
    }

}
