package frc.robot;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

public class Angle {
    private SparkMax AngleSparkMax = new SparkMax(33, com.revrobotics.spark.SparkLowLevel.MotorType.kBrushless);
    double kP = 0.085;
    double kI = 0.0001;
    double kD = 0.002;
    double EncoderValue;
    double Setvalue = 45;
    double MaxSpeed = 0.45;
    PIDController PID = new PIDController(kP, kI, kD);

    public void updateDashboard() {
        SmartDashboard.putNumber("P", kP);
        SmartDashboard.putNumber("I", kI);
        SmartDashboard.putNumber("D", kD);
        SmartDashboard.putNumber("Setvalue", Setvalue);
        SmartDashboard.putNumber("speed", MaxSpeed);
    }

    public void setValues() {
        kP = SmartDashboard.getNumber("P", kP);
        kI = SmartDashboard.getNumber("I", kI);
        kD = SmartDashboard.getNumber("D", kD);
        Setvalue = SmartDashboard.getNumber("Setvalue", 0);
        PID.setPID(kP, kI, kD);
    }

    public void adjustMotor() {
        double Output = PID.calculate(EncoderValue, Setvalue);
        AngleSparkMax.set(MathUtil.clamp(Output, -MaxSpeed, MaxSpeed));
    }

    public void updateEncoderValue() {
        SparkMaxConfig angleConfig = new SparkMaxConfig();
        angleConfig.encoder.positionConversionFactor(45);
        EncoderValue = AngleSparkMax.getEncoder().getPosition();
        SmartDashboard.putNumber("Encoder Value", EncoderValue);
    }

    public void manualangle(double speed) {
        AngleSparkMax.set(speed);
    }
}
