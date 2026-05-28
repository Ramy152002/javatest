package org.example;

abstract public class Engine {
    boolean startState=false;
    int speed =0;

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
        if (this.speed>200)this.speed=200;
        if(this.speed<0)this.speed=0;
    }

    public void increase(){
        speed++;
    }
    public void decrease(){
      if (speed==0)return;
      speed--;
    }
    public abstract String getType();

}
