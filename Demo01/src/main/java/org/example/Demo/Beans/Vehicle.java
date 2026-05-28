package org.example.Demo.Beans;

public class Vehicle {
   private String Name;
    private String Color;
    public static int counter=0;

    public Vehicle() {
        counter++;
    }

    public String getColor() {
        return Color;
    }

    public void setColor(String color) {
        Color = color;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "Name='" + Name + '\'' +
                ", Color='" + Color + '\'' +
                '}';
    }
}
