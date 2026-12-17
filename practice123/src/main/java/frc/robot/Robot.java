// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.XboxController;

/**
 * The methods in this class are called automatically corresponding to each mode, as described in
 * the TimedRobot documentation. If you change the name of this class or the package after creating
 * this project, you must also update the Main.java file in the project.
 */
public class Robot extends TimedRobot {
  XboxController m_xboxcontroller = new XboxController(0);
  SparkMax intake = new SparkMax(34,MotorType.kBrushless);
  SparkMax shooter1set1 = new SparkMax(28,MotorType.kBrushless);
  SparkMax shooter1set2 = new SparkMax(29,MotorType.kBrushless);
  SparkMax shooter2set1 = new SparkMax(30,MotorType.kBrushless);
  SparkMax shooter2set2 = new SparkMax(31,MotorType.kBrushless);
  public Robot() {
    
  }

  @Override
  public void robotPeriodic() {}

  @Override
  public void autonomousInit() {}

  @Override
  public void autonomousPeriodic() {}

  @Override
  public void teleopInit() {}

  @Override
  public void teleopPeriodic() {
    // if(m_xboxcontroller.getAButtonPressed()){
    //   intake.set(0.5);
    // }
    // if(m_xboxcontroller.getLeftBumperButtonPressed()){
    //   shooter1set1.set(1);
    //   shooter1set2.set(1);
    //   shooter2set1.set(0.5);
    //   shooter2set2.set(0.5);
    // }
    // if(m_xboxcontroller.getRightBumperButtonPressed()){
    //   shooter2set1.set(1);
    //   shooter2set2.set(1);
    //   shooter1set1.set(0.5);
    //   shooter1set2.set(0.5);
       if(m_xboxcontroller.getAButtonPressed()){
        shooter2set2.set(0.1);
       } else if(m_xboxcontroller.getBButtonPressed()){
        shooter2set2.set(0);
       }
    }
  

  @Override
  public void disabledInit() {}

  @Override
  public void disabledPeriodic() {}

  @Override
  public void testInit() {}

  @Override
  public void testPeriodic() {
  }

  @Override
  public void simulationInit() {}

  @Override
  public void simulationPeriodic() {}
}
