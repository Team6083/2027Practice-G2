package frc.robot;

import com.revrobotics.spark.SparkMax;

public class Feeder {
    private SparkMax FeederSparkMax = new SparkMax(32, com.revrobotics.spark.SparkLowLevel.MotorType.kBrushless);
    public void setFeederState(Boolean state) {
        if(state){
            FeederSparkMax.set(1);
        } else{
            FeederSparkMax.set(0);
        }
    }
    
}
