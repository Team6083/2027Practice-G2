// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import com.ctre.phoenix.motorcontrol.can.VictorSPX;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

/**
 * The methods in this class are called automatically corresponding to each
 * mode, as described in
 * the TimedRobot documentation. If you change the name of this class or the
 * package after creating
 * this project, you must also update the Main.java file in the project.
 */
public class Robot extends TimedRobot {
  SparkMax ShooterSparkMax1 = new SparkMax(28,com.revrobotics.spark.SparkLowLevel.MotorType.kBrushless);
  SparkMax ShooterSparkMax2 = new SparkMax(29,com.revrobotics.spark.SparkLowLevel.MotorType.kBrushless);
  SparkMax ShooterSparkMax3 = new SparkMax(30,com.revrobotics.spark.SparkLowLevel.MotorType.kBrushless);
  SparkMax ShooterSparkMax4 = new SparkMax(31,com.revrobotics.spark.SparkLowLevel.MotorType.kBrushless);
  SparkMax FeederSparkMax = new SparkMax(32, com.revrobotics.spark.SparkLowLevel.MotorType.kBrushless);
  SparkMax AngleSparkMax = new SparkMax(33, com.revrobotics.spark.SparkLowLevel.MotorType.kBrushless);
  SparkMax IntakeSparkMax = new SparkMax(34, com.revrobotics.spark.SparkLowLevel.MotorType.kBrushless);
  VictorSPX TransportVictorSPX = new VictorSPX(36);
  XboxController Controller = new XboxController(0);
  double kP = 1;
  double kI = 0;
  double kD = 0;
  double EncoderValue;
  double Setvalue;
  double MaxSpeed = 0.2;
  PIDController PID = new PIDController(kP, kI, kD);

  /**
   * This function is run when the robot is first started up and should be used
   * for any
   * initialization code.
   */
  public Robot() {
  }

  /**
   * This function is called every 20 ms, no matter the mode. Use this for items
   * like diagnostics
   * that you want ran during disabled, autonomous, teleoperated and test.
   *
   * <p>
   * This runs after the mode specific periodic functions, but before LiveWindow
   * and
   * SmartDashboard integrated updating.
   */
  @Override
  public void robotPeriodic() {
    EncoderValue = AngleSparkMax.getEncoder().getPosition();
    SmartDashboard.putNumber("Encoder Value", EncoderValue);
  }

  
  @Override
  public void autonomousInit() {
  }

  /** This function is called periodically during autonomous. */
  @Override
  public void autonomousPeriodic() {
  }

  /** This function is called once when teleop is enabled. */
  @Override
  public void teleopInit() {
    SmartDashboard.putNumber("P", kP);
    SmartDashboard.putNumber("I", kI);
    SmartDashboard.putNumber("D", kD);
    SmartDashboard.putNumber("Setvalue", Setvalue);
  }

  /** This function is called periodically during operator control. */
  @Override
  public void teleopPeriodic() {
    if(Controller.getXButtonPressed()){
      AngleSparkMax.set(MathUtil.clamp(PID.calculate(EncoderValue, Setvalue), -MaxSpeed, MaxSpeed));
    }else if(Controller.getAButtonPressed()){
      //TransportVictorSPX.set(VictorSPXControlMode.PercentOutput, 1);
      // FeederSparkMax.set(1);
    }else{
      TransportVictorSPX.set(com.ctre.phoenix.motorcontrol.ControlMode.PercentOutput, 0);
      FeederSparkMax.set(0);
    }
    
    kP = SmartDashboard.getNumber("P", kP);
    kI = SmartDashboard.getNumber("I", kI);
    kD = SmartDashboard.getNumber("D", kD);
    Setvalue = SmartDashboard.getNumber("Setvalue", 0);
    
  }

  /** This function is called once when the robot is disabled. */
  @Override
  public void disabledInit() {
  }

  /** This function is called periodically when disabled. */
  @Override
  public void disabledPeriodic() {
  }

  /** This function is called once when test mode is enabled. */
  @Override
  public void testInit() {
  }

  /** This function is called periodically during test mode. */
  @Override
  public void testPeriodic() {
  }

  /** This function is called once when the robot is first started up. */
  @Override
  public void simulationInit() {
  }

  /** This function is called periodically whilst in simulation. */
  @Override
  public void simulationPeriodic() {
  }
}
