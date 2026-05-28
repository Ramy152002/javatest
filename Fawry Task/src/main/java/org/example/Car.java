package org.example;

public class Car {

    private int year;
    private int model;
    private Engine engine;

    public int getSpeed(){
        return engine.speed;
    }
    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getModel() {
        return model;
    }

    public void setModel(int model) {
        this.model = model;
    }

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }
    public Car(String engine){
        if (engine=="Gas"){
            this.engine=new GasEngine();
        }
        else if (engine=="Electric"){this.engine=new ElectricEngine();}
        else if (engine=="Hybird"){this.engine= new HybridEngine();}
    }
    public Car (Engine engine){
        this.year=2026;
        this.model=3;
        this.engine=engine;
    }
    public Car(int year, int model) {
        this.year = year;
        this.model = model;
    }

    public Car(int year) {
        this.year = year;
    }
    public Car() {
    }

    public void start(){
        if (engine.startState==false){//!
            engine.startState=true;
            engine.setSpeed(0);
        }
    }

    public void stop(){
        engine.setSpeed(0);
        engine.startState=false;
    }

    public void accelerate(){
        engine.setSpeed(engine.getSpeed()+20);// call increase 20 times but this is not efficient
    }

    public void brake(){
        engine.setSpeed(engine.getSpeed()-20);
    }


    public String getCarType(){
        return  engine.getType();
    }

}
