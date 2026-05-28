package org.example;

public  class CarFactory {
    Engine engine;
    public static Car CreateCar(Engine engine){
        return new Car(engine);
    }

    public static Car CreateCar(String engine){
        return new Car(engine);
    }

    public static Car ReplaceEngine(Car car,Engine engine){
        car.setEngine(engine);
        return car;
    }
}
