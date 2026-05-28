package org.example;

public class HybridEngine extends Engine{
    private boolean electricEngineIsWorking=true;
    private ElectricEngine electricEngine=new ElectricEngine();
    private GasEngine gasEngine =new GasEngine();
    private Engine engine;
    public void setSpeed(int speed) {
        super.setSpeed(speed);
        //
        if(this.speed>=50){
            electricEngineIsWorking=false;
            electricEngine.setSpeed(0);
            gasEngine.setSpeed(this.speed);
        }
        else if (this.speed <50&&!electricEngineIsWorking){
            electricEngineIsWorking=true;
            electricEngine.setSpeed(this.speed);
            gasEngine.setSpeed(0);

        }
    }

    @Override
    public String getType() {
        return(electricEngineIsWorking?"Electric ":"Gas ");
    }

    public int getSpeed() {
        return speed;
    }


}
